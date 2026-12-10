package Sesiones;

import Controladores.Controlador;
import Controladores.ControllerLocator;
import Interfaces.Comunicador;
import Parser.Mensaje;
import Parser.MensajeParser;
import validador.ValidadorException;
import validador.ValidadorString;

public class Sesion implements Runnable {
    private final Comunicador comunicador;
    private final ControllerLocator locator;
    private final MensajeParser parser;
    private final DatosSesion datosSesion;

    public Sesion(Comunicador comunicador, ControllerLocator locator, MensajeParser parser) {
        this.comunicador = comunicador;
        this.locator = locator;
        this.parser = parser;
        this.datosSesion = new DatosSesion();
    }

    @Override
    public void run() {
        if (!solicitarNombreCliente()) {
            return;
        }

        comunicador.Envia(
            "Sesión iniciada para: " + datosSesion.getNombreCliente()
            + ". Escriba sus solicitudes o 'desconectar' para cerrar sesión."
        );

        boolean sesionActiva = true;

        while (sesionActiva) {
            try {
                String entrada = comunicador.Recibe();

                if (entrada == null || esComandoDesconexion(entrada)) {
                    comunicador.Envia("Sesión cerrada. ¡Hasta luego, " + datosSesion.getNombreCliente() + "!");
                    sesionActiva = false;
                    if (comunicador instanceof AutoCloseable) {
                        try {
                            ((AutoCloseable) comunicador).close();
                        } catch (Exception ignored) {
                        }
                    }
                    continue;
                }

                Mensaje mensaje = parser.parse(entrada);
                Controlador controlador = locator.obtener(mensaje.getRecurso());

                if (controlador == null) {
                    comunicador.Envia("Error: recurso no encontrado -> " + mensaje.getRecurso());
                } else {
                    String respuesta = controlador.ProcesarMensaje(mensaje, datosSesion);
                    comunicador.Envia(respuesta);
                }

            } catch (ValidadorException e) {
                comunicador.Envia("Error de validación: " + e.getMessage());
            } catch (Exception e) {
                comunicador.Envia("Error al procesar mensaje: " + e.getMessage());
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
                datosSesion.setNombreCliente(nombre);
                return true;
            } catch (ValidadorException e) {
                comunicador.Envia("Nombre inválido (" + e.getMessage() + "). Intente nuevamente:");
            }
        }
    }

    private boolean esComandoDesconexion(String entrada) {
        String cmd = entrada.trim().toLowerCase();
        return cmd.equals("desconectar")
            || cmd.equals("salir")
            || cmd.equals("exit");
    }
}