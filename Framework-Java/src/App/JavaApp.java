package App;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import Comunicadores.ComunicadorFactory;
import Controladores.Controlador;
import Controladores.ControllerLocator;
import Interfaces.Comunicador;
import Parser.MensajeParser;
import Sesiones.Sesion;

public class JavaApp {
    private final ControllerLocator locator;
    private final MensajeParser parser;
    private final boolean usarSockets;
    private final int puerto;

    private JavaApp(Builder builder) {
        this.locator = builder.locator;
        this.parser = builder.parser;
        this.usarSockets = builder.usarSockets;
        this.puerto = builder.puerto;
    }

    public void iniciar() {
        if (usarSockets) {
            iniciarServidorSockets();
        } else {
            iniciarModoConsola();
        }
    }

    private void iniciarModoConsola() {
        System.out.println("[JavaApp] Iniciando en modo CONSOLA...");
        Comunicador comunicador = ComunicadorFactory.crearConsola();
        while (true) {
            Sesion sesion = new Sesion(comunicador, locator, parser);
            sesion.run();
        }
    }

    private void iniciarServidorSockets() {
        System.out.println("[JavaApp] Servidor escuchando en el puerto " + puerto + "...");
        try (ServerSocket server = new ServerSocket(puerto)) {
            while (true) {
                Socket cliente = server.accept();
                System.out.println("[JavaApp] Cliente conectado desde: " + cliente.getRemoteSocketAddress());

                Comunicador comunicador = ComunicadorFactory.crearSocket(cliente);
                Sesion sesion = new Sesion(comunicador, locator, parser);

                Thread hiloSesion = new Thread(sesion);
                hiloSesion.start();
            }
        } catch (IOException e) {
            System.err.println("[JavaApp] Error en el servidor: " + e.getMessage());
        }
    }

    // ==================== BUILDER + FLUENT API ====================
    public static class Builder {
        private final ControllerLocator locator = new ControllerLocator();
        private MensajeParser parser = new MensajeParser();
        private boolean usarSockets = false;
        private int puerto = 8080;

        public Builder agregarControlador(String recurso, Controlador controlador) {
            this.locator.registrar(recurso, controlador);
            return this;
        }

        public Builder usarSockets() {
            this.usarSockets = true;
            return this;
        }

        public Builder usarConsola() {
            this.usarSockets = false;
            return this;
        }

        public Builder conPuerto(int puerto) {
            if (puerto <= 0 || puerto > 65535) {
                throw new IllegalArgumentException("Puerto inválido: " + puerto);
            }
            this.puerto = puerto;
            return this;
        }

        public Builder conParser(MensajeParser parser) {
            this.parser = parser;
            return this;
        }

        public JavaApp build() {
            return new JavaApp(this);
        }
    }
}