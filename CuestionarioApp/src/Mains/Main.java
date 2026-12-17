package Mains;

import App.OchurusApp;
import Contenedores.ContenedorHistorial;
import Contenedores.ContenedorPreguntas;
import Controladores.ControladorJuego;
import Controladores.ControladorPreguntas;
import Controladores.ControladorReportes;

public class Main {
    public static void main(String[] args) {
        ContenedorPreguntas contenedorPreguntas = new ContenedorPreguntas();
        ContenedorHistorial contenedorHistorial = new ContenedorHistorial();

        // Preguntas iniciales (una de cada categoria)
        contenedorPreguntas.agregarPregunta("¿Qué año es?", "2026", "Sistema", new String[]{"2022", "2020", "2019"}, "historia", false);
        contenedorPreguntas.agregarPregunta("¿Cuál es el símbolo del agua?", "H2O", "Sistema", new String[]{"CO2", "O2", "NaCl"}, "ciencia", false);
        contenedorPreguntas.agregarPregunta("¿Cuántos jugadores tiene un equipo de fútbol?", "11", "Sistema", new String[]{"9", "10", "12"}, "deporte", false);
        contenedorPreguntas.agregarPregunta("¿Capital de Argentina?", "Buenos Aires", "Sistema", new String[]{"Córdoba", "Rosario", "Mendoza"}, "geografia", false);
        contenedorPreguntas.agregarPregunta("¿Quién pintó la Mona Lisa?", "Leonardo da Vinci", "Sistema", new String[]{"Picasso", "Van Gogh", "Dalí"}, "arte", false);

        OchurusApp app = new OchurusApp.Builder()
                .agregarControlador("pregunta", () -> new ControladorPreguntas(contenedorPreguntas))
                .agregarControlador("juego", () -> new ControladorJuego(contenedorPreguntas, contenedorHistorial))
                .agregarControlador("reporte", () -> new ControladorReportes(contenedorHistorial, contenedorPreguntas))
                .usarSockets() // Cambiar a .usarConsola() si querés probar local sin ClientePrueba
                .conPuerto(8080)
                .build();

        app.iniciar();
    }
}