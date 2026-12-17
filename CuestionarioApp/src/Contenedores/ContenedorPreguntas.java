package Contenedores;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import Modelos.Pregunta;

public class ContenedorPreguntas {
    private final List<Pregunta> preguntas = new ArrayList<>();
    private int siguienteId = 1;

    public synchronized Pregunta agregarPregunta(String enunciado, String respuestaCorrecta, String creadaPor,
                                                 String[] respuestasIncorrectas, String categoria, boolean dificultad) {
        Pregunta nueva = new Pregunta(siguienteId, enunciado, respuestaCorrecta, creadaPor,
                respuestasIncorrectas, categoria, dificultad);
        preguntas.add(nueva);
        siguienteId++;
        return nueva;
    }

    public synchronized Pregunta buscarPorId(int id) {
        for (Pregunta pregunta : preguntas) {
            if (pregunta.getId() == id) {
                return pregunta;
            }
        }
        return null;
    }

    public synchronized List<Pregunta> listarPreguntas() {
        return new ArrayList<>(preguntas);
    }

    public synchronized String rankingCincoMejores() {
        return formatearRanking("=== Top 5 preguntas MEJOR respondidas ===", true);
    }

    public synchronized String rankingCincoPeores() {
        return formatearRanking("=== Top 5 preguntas PEOR respondidas ===", false);
    }

    private String formatearRanking(String titulo, boolean mejoresPrimero) {
        List<Pregunta> ranking = new ArrayList<>();
        for (Pregunta p : preguntas) {
            if (p.getAciertos() + p.getFallos() > 0) {
                ranking.add(p);
            }
        }
        if (ranking.isEmpty()) {
            return "Todavía no hay preguntas respondidas para armar ranking.";
        }

        if (mejoresPrimero) {
            ranking.sort((a, b) -> Double.compare(b.getPorcentajeAcierto(), a.getPorcentajeAcierto()));
        } else {
            ranking.sort((a, b) -> Double.compare(a.getPorcentajeAcierto(), b.getPorcentajeAcierto()));
        }

        int limite = Math.min(5, ranking.size());
        StringBuilder sb = new StringBuilder(titulo).append("\n");
        for (int i = 0; i < limite; i++) {
            Pregunta p = ranking.get(i);
            sb.append("#").append(p.getId()).append(" - ").append(p.getEnunciado())
              .append(" | aciertos: ").append(p.getAciertos())
              .append(" | fallos: ").append(p.getFallos())
              .append(" | ").append(String.format("%.1f", p.getPorcentajeAcierto())).append("%\n");
        }
        return sb.toString();
    }

    public synchronized List<Pregunta> obtenerUnaPorCategoria() {
        List<Pregunta> seleccion = new ArrayList<>();
        Random random = new Random();
        for (String categoria : Pregunta.getCategorias()) {
            List<Pregunta> deLaCategoria = new ArrayList<>();
            for (Pregunta pregunta : preguntas) {
                if (pregunta.getCategoria().equals(categoria)) {
                    deLaCategoria.add(pregunta);
                }
            }
            if (!deLaCategoria.isEmpty()) {
                seleccion.add(deLaCategoria.get(random.nextInt(deLaCategoria.size())));
            }
        }
        Collections.shuffle(seleccion);
        return seleccion;
    }

    public synchronized List<Pregunta> obtenerAlAzar(int cantidad) {
        List<Pregunta> copia = new ArrayList<>(preguntas);
        Collections.shuffle(copia);
        int limite = Math.min(cantidad, copia.size());
        return new ArrayList<>(copia.subList(0, limite));
    }
}
//package Contenedores;
//
//import java.util.ArrayList;
//import java.util.List;
//import Modelos.Pregunta;
//
//public class ContenedorPreguntas {
//    private final List<Pregunta> preguntas = new ArrayList<>();
//    private int siguienteId = 1;
//
//    public Pregunta agregarPregunta(String enunciado, String respuestaCorrecta, String creadaPor) {
//        //  crear Pregunta con siguienteId++, guardarla en la lista y devolverla
//        return null;
//    }
//
//    public Pregunta buscarPorId(int id) {
//        //  recorrer preguntas y devolver la que coincida con id (o null si no existe)
//        return null;
//    }
//
//    public String listarPreguntas() {
//        // devolver un String con el listado de preguntas (#id - enunciado - creadaPor)
//        return " implementar listado de preguntas";
//    }
//
//    public String obtenerEstadisticas() {
//        // filtrar preguntas con respuestas > 0, ordenar mejor respondidas y peor respondidas por % de acierto
//        return " implementar ranking de preguntas mejor y peor respondidas";
//    }
//}