package Mains;

import App.JavaApp;	
import Contenedores.ContenedorAutos;
import Controladores.AutoControlador;

public class Main {
    public static void main(String[] args) {
        ContenedorAutos contenedor = new ContenedorAutos();

        JavaApp app = new JavaApp.Builder()
                .agregarControlador("auto", new AutoControlador(contenedor))
                .usarConsola() // Cambiando esto a .usarConsola() corre por consola local
                .conPuerto(8080)
                .build();

        app.iniciar();
    }
}