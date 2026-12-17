package Modelos;

import java.util.List;

public class Pregunta {
    private static final List<String> CATEGORIAS = List.of("historia", "ciencia", "deporte", "geografia", "arte");

    private final int id;
    private final String enunciado;
    private final String respuestaCorrecta;
    private final String creadaPor;
    private final String[] respuestasIncorrectas;
    private final String categoria;
    private final boolean dificultad;
    private int aciertos;
    private int fallos;

    public Pregunta(int id, String enunciado, String respuestaCorrecta, String creadaPor,
                    String[] respuestasIncorrectas, String categoria, boolean dificultad) {
        if (respuestasIncorrectas == null || respuestasIncorrectas.length != 3) {
            throw new IllegalArgumentException("Se necesitan 3 respuestas incorrectas");
        }
        if (categoria == null || !CATEGORIAS.contains(categoria.trim().toLowerCase())) {
            throw new IllegalArgumentException("Categoria invalida. Use: " + CATEGORIAS);
        }
        this.id = id;
        this.enunciado = enunciado;
        this.respuestaCorrecta = respuestaCorrecta;
        this.creadaPor = creadaPor;
        this.respuestasIncorrectas = respuestasIncorrectas;
        this.categoria = categoria.trim().toLowerCase();
        this.dificultad = dificultad;
        this.aciertos = 0;
        this.fallos = 0;
    }

    public synchronized void registrarRespuesta(boolean esCorrecta) {
        if (esCorrecta) {
            aciertos++;
        } else {
            fallos++;
        }
    }

    public synchronized double getPorcentajeAcierto() {
        int total = aciertos + fallos;
        if (total == 0) {
            return 0.0;
        }
        return (aciertos * 100.0) / total;
    }

    public boolean esCorrecta(String respuesta) {
        if (respuesta == null) {
            return false;
        }
        return respuestaCorrecta.equalsIgnoreCase(respuesta.trim());
    }

    public static List<String> getCategorias() { return CATEGORIAS; }
    public int getId() { return id; }
    public String getEnunciado() { return enunciado; }
    public String getRespuestaCorrecta() { return respuestaCorrecta; }
    public String getCreadaPor() { return creadaPor; }
    public String[] getRespuestasIncorrectas() { return respuestasIncorrectas; }
    public String getCategoria() { return categoria; }
    public boolean isDificultad() { return dificultad; }
    public synchronized int getAciertos() { return aciertos; }
    public synchronized int getFallos() { return fallos; }

    @Override
    public String toString() {
        return "#" + id + " [" + categoria + "] " + enunciado
                + " (creada por " + creadaPor + ", "
                + String.format("%.1f", getPorcentajeAcierto()) + "% acierto)";
    }
}


//package Modelos;
//
//public class Pregunta {
//    private final int id;
//    private String enunciado;
//    private String respuestaCorrecta;
//    private String creadaPor;
//    private int aciertos;
//    private int fallos;
//
//    public Pregunta(int id, String enunciado, String respuestaCorrecta, String creadaPor) {
//        this.id = id;
//        this.enunciado = enunciado;
//        this.respuestaCorrecta = respuestaCorrecta;
//        this.creadaPor = creadaPor;
//        this.aciertos = 0;
//        this.fallos = 0;
//    }
//
//    public void registrarRespuesta(boolean esCorrecta) {
//        // incrementar aciertos si esCorrecta == true, o fallos si es false
//    }
//
//    public double getPorcentajeAcierto() {
//        //  calcular (aciertos * 100.0) / total, cuidando división por 0 si total == 0
//        return 0;
//    }
//
//    public int getId() { return id; }
//    public String getEnunciado() { return enunciado; }
//    public String getRespuestaCorrecta() { return respuestaCorrecta; }
//    public String getCreadaPor() { return creadaPor; }
//    public int getAciertos() { return aciertos; }
//    public int getFallos() { return fallos; }
//}