package Builder;

import Controladores.Controlador;
import Factory.ControladorFactory;
import java.util.function.Supplier;

import App.OchurusApp;

import java.util.HashMap;
import java.util.Map;
import Parser.MensajeParser;

public class BuilderApp {

	//usamos un diccionario de factories para escalar a la posibilidad 
	//de mas controladores, ej controladorAutos , Controlador Cuestionario 
	
	private Map<String, ControladorFactory> factories = new HashMap<>();

	// en ochurus app- run if con true=consola, false =soquets
	private boolean consolaDefault = true;
	private MensajeParser parser;
	private int puerto = 5000;   // valor por defecto
	
	public BuilderApp usarConsola() {
	    this.consolaDefault = true;
	    return this;
	}
	
	public BuilderApp usarSockets() {
	    this.consolaDefault = false;
	    return this;
	}
	public BuilderApp setParser(MensajeParser parser) {
	    this.parser = parser;
	    return this;
	}

	public BuilderApp setPuerto(int puerto) {
	    if (puerto < 1 || puerto > 65535) {
	        throw new IllegalArgumentException("Puerto invalido: " + puerto);
	    }
	    this.puerto = puerto;
	    return this;
}

	///recurso es nombre con el que se registra el controlador ("juego", "reporte")
	//Supplier para indicar que debera crearse cuando se llame al builderApp 
	
	public BuilderApp controlador(String recurso,Supplier<Controlador> controladorSupplier) {
			if (recurso == null || recurso.isBlank()) {
				throw new IllegalArgumentException("El recurso no puede estar vacio");
			}
			if (controladorSupplier == null) {
				throw new IllegalArgumentException("Falta el supplier del controlador para: " + recurso);
			}
			
			
			//verifica que la clave no exista 
			if (factories.get(recurso) != null) {
				
				throw new IllegalStateException("Ya hay un controlador registrado para: " + recurso);
			}
			// La lambda (Supplier) se crea en el Main: () -> new ControladorJuego(sl).
			// Acá se guarda dentro de una ControladorFactory; todavía no se crea ningún controlador.
			// En cada sesión, BuilderSesion llama a factory.crear(), que ejecuta supplier.get()
			// y recién ahí se crea un controlador nuevo.
			//Guarda la factory con la lambda: el controlador se crea después, en cada sesión.
			factories.put(recurso, new ControladorFactory(controladorSupplier));
			return this;
		}
	//devolver una copia de todas las factories 
	public Map<String, ControladorFactory> getFactories() {
	return Map.copyOf(factories);
	}
	 public OchurusApp build() {
    if (parser == null) {
        throw new IllegalStateException("Falta el parser");
    }
    if (factories.isEmpty()) {
        throw new IllegalStateException("Falta registrar al menos un controlador");
    }
    return new OchurusApp(Map.copyOf(factories), parser, consolaDefault, puerto);
	 }
}
