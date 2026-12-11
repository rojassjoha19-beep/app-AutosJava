package Sesiones;

import Controladores.Controlador;
import Controladores.ControllerLocator;
import Interfaces.Comunicador;
import Parser.Mensaje;
import Parser.MensajeParser;
import validador.ValidadorException;
import validador.ValidadorString;

public class Sesion implements Runnable {
    private final Contexto contexto;
    private final Comunicador comunicador;
    private final ControllerLocator locator;
    private final MensajeParser parser;

    public Sesion(Comunicador comunicador, ControllerLocator locator, MensajeParser parser) {
        this.comunicador = comunicador;
        this.locator = locator;
        this.parser = parser;
        this.contexto = new Contexto();
    }

    @Override
    public void run() {
        try {
            if (!solicitarNombreCliente()) {
                return;
            }

            comunicador.Envia(
                "Sesión iniciada para: " + contexto.getNombreCliente()
                + ". Envíe su solicitud o escriba 'desconectar' para salir."
            );

            boolean sesionActiva = true;
            while (sesionActiva) {
                try {
                    String mensajeIngresado = comunicador.Recibe();

                    if (mensajeIngresado == null || esComandoDesconexion(mensajeIngresado)) {
                        comunicador.Envia("Sesión cerrada. ¡Hasta luego, " + contexto.getNombreCliente() + "!");
                        sesionActiva = false;
                        continue;
                    }

                    Mensaje mensajeParseado = parser.parse(mensajeIngresado);
                    Controlador controlador = locator.obtener(mensajeParseado.getRecurso());

                    if (controlador == null) {
                        comunicador.Envia("Error: recurso no encontrado -> " + mensajeParseado.getRecurso());
                    } else {
                        String respuesta = controlador.ProcesarMensaje(mensajeParseado, contexto);
                        comunicador.Envia(respuesta);
                    }
                } catch (ValidadorException e) {
                    comunicador.Envia("Error de validación: " + e.getMessage());
                } catch (Exception e) {
                    comunicador.Envia("Error: mensaje inválido (" + e.getMessage() + ")");
                }
            }
        } finally {
            contexto.limpiarContexto();
            if (comunicador instanceof AutoCloseable) {
                try {
                    ((AutoCloseable) comunicador).close();
                } catch (Exception ignored) {
                }
            }
        }
    }

    private boolean solicitarNombreCliente() {
        comunicador.Envia("=== NUEVA SESIÓN === Ingrese su nombre de cliente:");
        while (true) {
            try {
                String entrada = comunicador.Recibe();
                if (entrada == null) {
                    return false;
                }
                String nombre = ValidadorString.from(entrada)
                        .validarLongitud(2, 40)
                        .obtenerValor()
                        .trim();
                contexto.setNombreCliente(nombre);
                return true;
            } catch (ValidadorException e) {
                comunicador.Envia("Nombre inválido (" + e.getMessage() + "). Intente nuevamente:");
            }
        }
    }

    private boolean esComandoDesconexion(String entrada) {
        String cmd = entrada.trim().toLowerCase();
        return cmd.equals("desconectar") || cmd.equals("salir") || cmd.equals("exit");
    }
}