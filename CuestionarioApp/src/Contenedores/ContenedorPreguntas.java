package Contenedores;

import java.util.ArrayList;
import java.util.List;
import Modelos.Pregunta;

public class ContenedorPreguntas {
    private final List<Pregunta> preguntas = new ArrayList<>();
    private int siguienteId = 1;

    public synchronized Pregunta agregarPregunta(String enunciado, String respuestaCorrecta, String creadaPor) {
        //  crear Pregunta con siguienteId++, guardarla en la lista y devolverla
        return null;
    }

    public synchronized Pregunta buscarPorId(int id) {
        //  recorrer preguntas y devolver la que coincida con id (o null si no existe)
        return null;
    }

    public synchronized String listarPreguntas() {
        // devolver un String con el listado de preguntas (#id - enunciado - creadaPor)
        return "TODO: implementar listado de preguntas";
    }

    public synchronized String obtenerEstadisticas() {
        // filtrar preguntas con respuestas > 0, ordenar mejor respondidas y peor respondidas por % de acierto
        return "TODO: implementar ranking de preguntas mejor y peor respondidas";
    }
}