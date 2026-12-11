package Controladores;

import Contenedores.ContenedorPreguntas;
import Parser.Mensaje;
import Sesiones.Contexto;

public class ControladorPreguntas extends Controlador {
    private static final String CLAVE_PUNTAJE = "puntaje";
    private final ContenedorPreguntas contenedor;

    public ControladorPreguntas(ContenedorPreguntas contenedor) {
        this.contenedor = contenedor;
    }

    @Override
    public String ProcesarMensaje(Mensaje mensajee, Contexto contexto) {
        switch (mensajee.getAccion()) {
            case "alta":
                return darDeAlta(mensajee, contexto);
            case "listar":
                return listar();
            case "responder":
                return responder(mensajee, contexto);
            case "mipuntaje":
                return verMiPuntaje(contexto);
            case "estadisticas":
                return verEstadisticas();
            default:
                return "Acción no reconocida. Opciones: alta, listar, responder, mipuntaje, estadisticas";
        }
    }

    private String darDeAlta(Mensaje mensajee, Contexto contexto) {
        //  validar "enunciado" y "respuesta" con ValidadorString
        //  guardar en contenedor pasando contexto.getNombreCliente()
        return "TODO: alta de pregunta";
    }

    private String listar() {
        return contenedor.listarPreguntas();
    }

    private String responder(Mensaje mensajee, Contexto contexto) {
        //  validar "id" con ValidadorInt y "respuesta" con ValidadorString
        // buscar pregunta en contenedor, llamar a p.registrarRespuesta(acierto)
        // si acierta, sumar puntos en contexto.setAtributo(CLAVE_PUNTAJE, nuevoPuntaje)
        return "TODO: responder pregunta";
    }

    private String verMiPuntaje(Contexto contexto) {
        int puntaje = contexto.getInt(CLAVE_PUNTAJE, 0);
        return "Puntaje de " + contexto.getNombreCliente() + ": " + puntaje + " pts";
    }

    private String verEstadisticas() {
        return contenedor.obtenerEstadisticas();
    }
}