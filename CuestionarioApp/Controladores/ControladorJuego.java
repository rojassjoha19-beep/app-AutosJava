package Controladores;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import Contenedores.ContenedorHistorial;
import Contenedores.ContenedorPreguntas;
import Servicios.ServiceLocator;
import Parser.Mensaje;
import Sesiones.Contexto;
import Modelos.Partida;
import Modelos.Pregunta;

public class ControladorJuego extends Controlador {

    private ContenedorPreguntas contenedor;
    private ContenedorHistorial historial;

    public ControladorJuego(ServiceLocator sl) {
        super(sl);
        this.contenedor = (ContenedorPreguntas) getServiceLocator().obtener("preguntas");
        this.historial = (ContenedorHistorial) getServiceLocator().obtener("historial");
    }

    @Override
    public String ProcesarMensaje(Mensaje mensajee, Contexto contextoSesion) {
        String[] parametros = mensajee.getParametros();

        switch (mensajee.getAccion()) {
            case "iniciar": {
                List<Pregunta> seleccion = contenedor.obtenerUnaPorCategoria();
                if (seleccion.isEmpty()) {
                    return "No hay preguntas disponibles para jugar";
                }

                List<String> insignias = new ArrayList<>();
                contextoSesion.setAtributo("listaPreguntas", seleccion);
                contextoSesion.setAtributo("indicePregunta", 0);
                contextoSesion.setAtributo("puntaje", 0);
                contextoSesion.setAtributo("insignias", insignias);

                // devolver la primera pregunta de la lista CON SUS OPCIONES
                Pregunta pregunta1 = seleccion.get(0);

                List<String> opciones = new ArrayList<>();
                opciones.add(pregunta1.getRespuestaCorrecta());
                for (String incorrecta : pregunta1.getRespuestasIncorrectas()) {
                    opciones.add(incorrecta);
                }

                // se mezclan y van al contexto
                Collections.shuffle(opciones);
                contextoSesion.setAtributo("opciones", opciones);
                contextoSesion.setAtributo("preguntaActual", pregunta1);

                StringBuilder sb = new StringBuilder();
                sb.append("Pregunta: ")
                  .append(pregunta1.getEnunciado())
                  .append("\n");

                for (int i = 0; i < opciones.size(); i++) {
                    sb.append(i + 1)
                      .append(") ")
                      .append(opciones.get(i))
                      .append("\n");
                }
                return sb.toString();
            }
            case "responder": {
                Pregunta preguntaActual = (Pregunta) contextoSesion.getAtributo("preguntaActual");
                List<String> opciones = (List<String>) contextoSesion.getAtributo("opciones");
                List<Pregunta> listaPreguntas = (List<Pregunta>) contextoSesion.getAtributo("listaPreguntas");
                List<String> insignias = (List<String>) contextoSesion.getAtributo("insignias");

                if (preguntaActual == null || opciones == null || listaPreguntas == null || insignias == null) {
                    return "No hay una pregunta activa para responder";
                }

                int indicePregunta = (int) contextoSesion.getAtributo("indicePregunta");
                int puntaje = (int) contextoSesion.getAtributo("puntaje");

                if (indicePregunta >= listaPreguntas.size()) {
                    return "No hay más preguntas para responder";
                }

                if (parametros.length < 1) {
                    return "Falta parámetro de respuesta";
                }

                int respuestaSeleccionada;
                try {
                    respuestaSeleccionada = Integer.parseInt(parametros[0].split("=")[1]) - 1; // Restar 1 para convertir a índice
                } catch (NumberFormatException e) {
                    return "Parámetro de respuesta inválido";
                }

                if (respuestaSeleccionada < 0 || respuestaSeleccionada >= opciones.size()) {
                    return "Respuesta inválida";
                }

                String respuestaElegida = opciones.get(respuestaSeleccionada);
                boolean esCorrecta = preguntaActual.esCorrecta(respuestaElegida);

                if (esCorrecta) {
                    puntaje++;
                    preguntaActual.registrarRespuesta(true);
                    insignias.add(preguntaActual.getCategoria());
                } else {
                    preguntaActual.registrarRespuesta(false);
                }

                indicePregunta++;
                contextoSesion.setAtributo("indicePregunta", indicePregunta);
                contextoSesion.setAtributo("puntaje", puntaje);

                if (indicePregunta < listaPreguntas.size()) {
                    Pregunta siguientePregunta = listaPreguntas.get(indicePregunta);

                    List<String> nuevasOpciones = new ArrayList<>();
                    nuevasOpciones.add(siguientePregunta.getRespuestaCorrecta());
                    for (String incorrecta : siguientePregunta.getRespuestasIncorrectas()) {
                        nuevasOpciones.add(incorrecta);
                    }
                    Collections.shuffle(nuevasOpciones);

                    contextoSesion.setAtributo("opciones", nuevasOpciones);
                    contextoSesion.setAtributo("preguntaActual", siguientePregunta);

                    StringBuilder sb = new StringBuilder();
                    sb.append("Pregunta: ")
                      .append(siguientePregunta.getEnunciado())
                      .append("\n");

                    for (int i = 0; i < nuevasOpciones.size(); i++) {
                        sb.append(i + 1)
                          .append(") ")
                          .append(nuevasOpciones.get(i))
                          .append("\n");
                    }
                    return sb.toString();
                } else {
                    return "Juego terminado. Puntaje final: " + puntaje + "/" + listaPreguntas.size();
                }
            }
            case "terminar": {
                List<Pregunta> listaPreguntas = (List<Pregunta>) contextoSesion.getAtributo("listaPreguntas");
                List<String> insignias = (List<String>) contextoSesion.getAtributo("insignias");

                if (listaPreguntas == null || insignias == null) {
                    return "No hay juego activo";
                }

                int indicePregunta = (int) contextoSesion.getAtributo("indicePregunta");
                int puntaje = (int) contextoSesion.getAtributo("puntaje");

                Partida partida = new Partida(contextoSesion.getNombreCliente(), "clasico",
                        indicePregunta, puntaje, puntaje * 10, insignias);

                historial.registrarPartida(partida);

                contextoSesion.setAtributo("listaPreguntas", null);
                contextoSesion.setAtributo("indicePregunta", null);
                contextoSesion.setAtributo("puntaje", null);
                contextoSesion.setAtributo("insignias", null);

                return "Juego terminado. Puntaje final: " + puntaje + "/" + indicePregunta;
            }
            default:
                return "Acción no reconocida";
        }
    }
}