package Controladores;

import java.util.List;
import Contenedores.ContenedorPreguntas;
import Modelos.Pregunta;
import Parser.Mensaje;
import Sesiones.Contexto;
import validador.ValidadorString;

public class ControladorPreguntas extends Controlador {
    private final ContenedorPreguntas contenedor;

    public ControladorPreguntas(ContenedorPreguntas contenedor) {
        this.contenedor = contenedor;
    }

    @Override
    public String ProcesarMensaje(Mensaje mensajee, Contexto contexto) {
        switch (mensajee.getAccion()) {
            case "alta": {
                String enunciado = ValidadorString.from(mensajee.getParametro("enunciado"))
                        .validarLongitud(3, 200).obtenerValor();
                String correcta = ValidadorString.from(mensajee.getParametro("correcta"))
                        .validarLongitud(1, 100).obtenerValor();

                String[] incorrectas = new String[3];
                incorrectas[0] = ValidadorString.from(mensajee.getParametro("inc1")).validarLongitud(1, 100).obtenerValor();
                incorrectas[1] = ValidadorString.from(mensajee.getParametro("inc2")).validarLongitud(1, 100).obtenerValor();
                incorrectas[2] = ValidadorString.from(mensajee.getParametro("inc3")).validarLongitud(1, 100).obtenerValor();

                String categoria = ValidadorString.from(mensajee.getParametro("categoria"))
                        .validarLongitud(2, 30).obtenerValor();
                boolean dificultad = Boolean.parseBoolean(mensajee.getParametro("dificultad"));

                String creadaPor = contexto.getNombreCliente();
                Pregunta creada = contenedor.agregarPregunta(
                        enunciado, correcta, creadaPor, incorrectas, categoria, dificultad
                );
                return "Pregunta #" + creada.getId() + " creada por " + creadaPor;
            }
            case "listar": {
                List<Pregunta> preguntasL = contenedor.listarPreguntas();
                if (preguntasL.isEmpty()) {
                    return "No hay preguntas en la lista.";
                }
                StringBuilder sb = new StringBuilder();
                for (Pregunta p : preguntasL) {
                    sb.append(p.toString()).append("\n");
                }
                return sb.toString();
            }
            default:
                return "Acción no reconocida. Opciones: alta, listar";
        }
    }
}//package Controladores;
//
//import Contenedores.ContenedorPreguntas;
//import Parser.Mensaje;
//import Sesiones.Contexto;
//
//public class ControladorPreguntas extends Controlador {
//    private static final String CLAVE_PUNTAJE = "puntaje";
//    private final ContenedorPreguntas contenedor;
//
//    public ControladorPreguntas(ContenedorPreguntas contenedor) {
//        this.contenedor = contenedor;
//    }
//
//    @Override
//    public String ProcesarMensaje(Mensaje mensajee, Contexto contexto) {
//        switch (mensajee.getAccion()) {
//            case "alta":
//                return darDeAlta(mensajee, contexto);
//            case "listar":
//                return listar();
//            case "responder":
//                return responder(mensajee, contexto);
//            case "mipuntaje":
//                return verMiPuntaje(contexto);
//            case "estadisticas":
//                return verEstadisticas();
//            default:
//                return "Acción no reconocida. Opciones: alta, listar, responder, mipuntaje, estadisticas";
//        }
//    }
//
//    private String darDeAlta(Mensaje mensajee, Contexto contexto) {
//        //  validar "enunciado" y "respuesta" con ValidadorString
//        //  guardar en contenedor pasando contexto.getNombreCliente()
//        return "TODO: alta de pregunta";
//    }
//
//    private String listar() {
//        return contenedor.listarPreguntas();
//    }
//
//    private String responder(Mensaje mensajee, Contexto contexto) {
//        //  validar "id" con ValidadorInt y "respuesta" con ValidadorString
//        // buscar pregunta en contenedor, llamar a p.registrarRespuesta(acierto)
//        // si acierta, sumar puntos en contexto.setAtributo(CLAVE_PUNTAJE, nuevoPuntaje)
//        return "TODO: responder pregunta";
//    }
//
//    private String verMiPuntaje(Contexto contexto) {
//        int puntaje = contexto.getInt(CLAVE_PUNTAJE, 0);
//        return "Puntaje de " + contexto.getNombreCliente() + ": " + puntaje + " pts";
//    }
//
//    private String verEstadisticas() {
//        return contenedor.obtenerEstadisticas();
//    }
//}