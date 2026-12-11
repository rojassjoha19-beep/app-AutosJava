package Mains;

import App.OchurusApp;
import Contenedores.ContenedorAutos;
import Controladores.AutoControlador;

public class Main {
    public static void main(String[] args) {
        ContenedorAutos contenedor = new ContenedorAutos();

        OchurusApp app = new OchurusApp.Builder()
                .agregarControlador("auto", () -> new AutoControlador(contenedor))
                .usarConsola()
                .conPuerto(8080)
                .build();

        app.iniciar();
    }
}