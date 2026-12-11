package Mains;

import App.OchurusApp;
import Contenedores.ContenedorPreguntas;
import Controladores.ControladorPreguntas;

public class Main {
    public static void main(String[] args) {
        ContenedorPreguntas contenedor = new ContenedorPreguntas();

        OchurusApp app = new OchurusApp.Builder()
                .agregarControlador("pregunta", () -> new ControladorPreguntas(contenedor))
                .usarConsola()
                .conPuerto(8080)
                .build();

        app.iniciar();
    }
}