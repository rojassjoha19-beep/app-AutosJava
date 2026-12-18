package Mains;

import App.OchurusApp;
import Builder.BuilderApp;
import Builder.BuilderServiceLocator;
import Builder.BuilderSesion;
import Comunicadores.ComunicadorConsola;
import Contenedores.ContenedorPreguntas;
import Contenedores.ContenedorHistorial;
import Controladores.ControllerLocator;
import Controladores.ControladorJuego;
import Controladores.ControladorPreguntas;
import Controladores.ControladorReportes;
import Interfaces.Comunicador;
import Parser.MensajeParser;
import Servicios.ServiceLocator;
import Sesiones.Sesion;
import java.util.List;
import Modelos.Partida;

public class Main {
    public static void main(String[] args) {

    	//builder conoce metodos de sl porque lo construye
    	//Servicios compartidos, se cren una sola vez
    	ServiceLocator sl = new BuilderServiceLocator()
    			.agregar("historial",  new ContenedorHistorial())
    			.agregar("preguntas",   new ContenedorPreguntas())
    			.build();

    	//preguntas de prueba
    	ContenedorPreguntas preguntas = (ContenedorPreguntas) sl.obtener("preguntas");
    	preguntas.agregarPregunta("¿Que anio es?", "2026", "Natali", new String[]{"2022", "2020", "2019"}, "historia");
    	preguntas.agregarPregunta("¿Cuál es el símbolo del agua?", "H2O", "Sistema", new String[]{"CO2", "O2", "NaCl"}, "ciencia");
    	preguntas.agregarPregunta("¿Cuántos jugadores tiene un equipo de fútbol?", "11", "Sistema", new String[]{"9", "10", "12"}, "deporte");
    	preguntas.agregarPregunta("¿Capital de Argentina?", "Buenos Aires", "Sistema", new String[]{"Córdoba", "Rosario", "Mendoza"}, "geografia");
    	preguntas.agregarPregunta("¿Quién pintó la Mona Lisa?", "Leonardo da Vinci", "Sistema", new String[]{"Picasso", "Van Gogh", "Dalí"}, "arte");
    	preguntas.agregarPregunta("¿En qué año llegó Colón a América?", "1492", "Sistema", new String[]{"1510", "1453", "1500"}, "historia");
    	preguntas.agregarPregunta("¿Cuál es el planeta más grande del sistema solar?", "Jupiter", "Sistema", new String[]{"Saturno", "Marte", "Neptuno"}, "ciencia");
    	preguntas.agregarPregunta("¿Cuántos sets se juegan como máximo en un partido masculino de Grand Slam?", "5", "Sistema", new String[]{"3", "4", "6"}, "deporte");
    	preguntas.agregarPregunta("¿Cuál es el río más largo de América del Sur?", "Amazonas", "Sistema", new String[]{"Paraná", "Orinoco", "Río de la Plata"}, "geografia");
    	preguntas.agregarPregunta("¿Quién compuso la Novena Sinfonía?", "Beethoven", "Sistema", new String[]{"Mozart", "Bach", "Vivaldi"}, "arte");
		OchurusApp app = new BuilderApp()
				.controlador("pregunta", () -> new ControladorPreguntas(sl))
				.controlador("juego", () -> new ControladorJuego(sl))
				.controlador("reporte", () -> new ControladorReportes(sl))
				.setParser(new MensajeParser())
				.usarSockets()
				
				//.usarConsola()
				.setPuerto(8080)
				.build();

    	app.run();
    }
}