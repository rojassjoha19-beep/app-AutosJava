package Comunicadores;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

import Interfaces.Comunicador;

public class ComunicadorWeb implements Comunicador, AutoCloseable {

    private static final String FIN = "__OCHURUS_FIN__";

    private final BlockingQueue<String> entradaCliente = new LinkedBlockingQueue<>();
    private final BlockingQueue<String> salidaServidor = new LinkedBlockingQueue<>();
    private volatile boolean activo = true;

    @Override
    public void Envia(String mensaje) {
        if (activo && mensaje != null) {
            salidaServidor.offer(mensaje);
        }
    }

    @Override
    public String Recibe() {
        if (!activo) {
            return null;
        }
        try {
            String mensaje = entradaCliente.take();
            if (FIN.equals(mensaje) || !activo) {
                return null;
            }
            return mensaje;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    public String esperarRespuesta() throws InterruptedException {
        String respuesta = salidaServidor.poll(10, TimeUnit.SECONDS);
        return respuesta != null ? respuesta : "Error: tiempo de espera agotado.";
    }

    public synchronized String enviarYEsperar(String comando) throws InterruptedException {
        if (!activo) {
            return "Sesión cerrada.";
        }
        entradaCliente.offer(comando);
        return esperarRespuesta();
    }

    public boolean estaActivo() {
        return activo;
    }

    @Override
    public void close() {
        activo = false;
        entradaCliente.offer(FIN);
    }
}