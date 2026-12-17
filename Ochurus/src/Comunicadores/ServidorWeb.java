package Comunicadores;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import Builder.BuilderSesion;
import Factory.ComunicadorFactory;
import Factory.ControladorFactory;
import Parser.MensajeParser;
import Sesiones.Sesion;

public class ServidorWeb {

    private final int puerto;
    private final MensajeParser parser;
    private final Map<String, ControladorFactory> factories;
    private final Map<String, ComunicadorWeb> sesiones = new ConcurrentHashMap<>();

    public ServidorWeb(int puerto, MensajeParser parser, Map<String, ControladorFactory> factories) {
        this.puerto = puerto;
        this.parser = parser;
        this.factories = factories;
    }

    public void iniciar() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(puerto), 0);
            server.createContext("/", this::manejarIndex);
            server.createContext("/api/sesion", this::manejarNuevaSesion);
            server.createContext("/api/mensaje", this::manejarMensaje);
            server.setExecutor(Executors.newCachedThreadPool());
            server.start();
            System.out.println("[Ochurus] Servidor WEB activo en http://localhost:" + puerto);
        } catch (IOException e) {
            System.err.println("[Ochurus] Error al iniciar servidor web: " + e.getMessage());
        }
    }

    private void manejarIndex(HttpExchange exchange) throws IOException {
        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            enviarRespuesta(exchange, 405, "text/plain", "Método no permitido");
            return;
        }
        Path archivo = Path.of("index.html");
        if (!Files.exists(archivo)) {
            enviarRespuesta(exchange, 404, "text/plain", "No se encontró index.html en la raíz del proyecto.");
            return;
        }
        byte[] html = Files.readAllBytes(archivo);
        enviarBytes(exchange, 200, "text/html; charset=UTF-8", html);
    }

    private void manejarNuevaSesion(HttpExchange exchange) throws IOException {
        agregarCors(exchange);
        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }
        if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            enviarRespuesta(exchange, 405, "text/plain", "Método no permitido");
            return;
        }

        try {
            ComunicadorWeb comunicador = ComunicadorFactory.crearWeb();
            Sesion sesion = new BuilderSesion()
                    .setComunicador(comunicador)
                    .setParser(parser)
                    .setFactories(factories)
                    .build();

            new Thread(sesion).start();

            // Consume el mensaje inicial ("=== NUEVA SESIÓN === Ingrese su nombre de cliente:")
            String bienvenida = comunicador.esperarRespuesta();
            String nombre = leerBody(exchange).trim();

            String salida = bienvenida;
            if (!nombre.isEmpty()) {
                salida = comunicador.enviarYEsperar(nombre);
                if (salida.startsWith("Nombre inválido")) {
                    comunicador.close();
                    enviarRespuesta(exchange, 400, "text/plain", salida);
                    return;
                }
            }

            String sessionId = UUID.randomUUID().toString();
            sesiones.put(sessionId, comunicador);
            enviarRespuesta(exchange, 200, "text/plain", sessionId);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            enviarRespuesta(exchange, 500, "text/plain", "Error iniciando sesión.");
        }
    }

    private void manejarMensaje(HttpExchange exchange) throws IOException {
        agregarCors(exchange);
        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }
        if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            enviarRespuesta(exchange, 405, "text/plain", "Método no permitido");
            return;
        }

        String body = leerBody(exchange);
        String[] partes = body.split("\n", 2);
        if (partes.length < 2) {
            enviarRespuesta(exchange, 400, "text/plain", "Formato inválido. Se esperaba sessionId\\ncomando");
            return;
        }

        String sessionId = partes[0].trim();
        String comando = partes[1];

        ComunicadorWeb comunicador = sesiones.get(sessionId);
        if (comunicador == null || !comunicador.estaActivo()) {
            enviarRespuesta(exchange, 404, "text/plain", "Sesión no encontrada o expirada.");
            return;
        }

        try {
            String respuesta = comunicador.enviarYEsperar(comando);
            if (!comunicador.estaActivo()) {
                sesiones.remove(sessionId);
            }
            enviarRespuesta(exchange, 200, "text/plain", respuesta);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            enviarRespuesta(exchange, 500, "text/plain", "Error procesando el mensaje.");
        }
    }

    private String leerBody(HttpExchange exchange) throws IOException {
        try (InputStream is = exchange.getRequestBody()) {
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private void agregarCors(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
    }

    private void enviarRespuesta(HttpExchange exchange, int status, String contentType, String texto) throws IOException {
        enviarBytes(exchange, status, contentType + "; charset=UTF-8", texto.getBytes(StandardCharsets.UTF_8));
    }

    private void enviarBytes(HttpExchange exchange, int status, String contentType, byte[] bytes) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}