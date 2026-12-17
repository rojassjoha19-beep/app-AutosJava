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
    	preguntas.agregarPregunta("¿Qué año es?", "2026", "Natali", new String[]{"2022", "2020", "2019"}, "historia");
    	preguntas.agregarPregunta("¿Cuál es el símbolo del agua?", "H2O", "Sistema", new String[]{"CO2", "O2", "NaCl"}, "ciencia");
    	preguntas.agregarPregunta("¿Cuántos jugadores tiene un equipo de fútbol?", "11", "Sistema", new String[]{"9", "10", "12"}, "deporte");
    	preguntas.agregarPregunta("¿Capital de Argentina?", "Buenos Aires", "Sistema", new String[]{"Córdoba", "Rosario", "Mendoza"}, "geografia");
    	preguntas.agregarPregunta("¿Quién pintó la Mona Lisa?", "Leonardo da Vinci", "Sistema", new String[]{"Picasso", "Van Gogh", "Dalí"}, "arte");

    	
		
		// BuilderSesion crea los controladores con sus factories. La lambda les pasa el Service Locator: () -> new ControladorPreguntas(sl). En el constructor, el controlador:
		//
		//		llama a super(sl);
		//		pide el contenedor con getServiceLocator().obtener("preguntas");
		//		lo castea a ContenedorPreguntas y lo guarda en un atributo propio.
		//
		//Resumen del recorrido
		//MainCuestionario crea ContenedorPreguntas → lo registra en el Service Locator con la clave "preguntas" → cada controlador, al crearse,
		//lo pide con esa clave → todos trabajan sobre el mismo contenedor
    	//builder app
    	//builder services
    	//builder.build; sesion.run();
    	// ControllerLocator locator = new ControllerLocator();
    	// AutoControlador controladorA = new AutoControlador(contenedor);
        //locator.registrar("auto", controladorA);
    	// Sesion sesionInicial = new BuilderSesion()
    	//		 .setComunicador(new ComunicadorConsola())
    	//		 .setParser(new MensajeParser())
    	//		 .setLocator(locator)
    	//		 .build();

    	// App: por ahora solo el controlador de reportes (los de juego y preguntas se agregan despues)
		OchurusApp app = new BuilderApp()
				.controlador("pregunta", () -> new ControladorPreguntas(sl))
				.controlador("juego", () -> new ControladorJuego(sl))
				.controlador("reporte", () -> new ControladorReportes(sl))
				.setParser(new MensajeParser())
				.usarSockets()
				.setPuerto(8080)
				.build();

    	// StringBuilder sb = new StringBuilder();
    	// sb.append("ho");
    	// sb.append("la");
    	// String s = sb.toString();
    	//o con factory
        //main -> builder app -> buildersesion, builder locator .... crear sesion factory para crear controladores .
        //agregar pregunta con factory
    	app.run();
    }
}