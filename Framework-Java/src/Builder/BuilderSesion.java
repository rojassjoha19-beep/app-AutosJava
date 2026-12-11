package Builder;
import Sesiones.Sesion;
import Interfaces.Comunicador;

import java.util.Map;

import Controladores.Controlador;
import Controladores.ControllerLocator;
import Factory.ControladorFactory;
import Parser.MensajeParser;


public class BuilderSesion {
	
	private Comunicador comunicador ;
	private MensajeParser parser;
	private ControladorFactory factory;
	private Map<String, ControladorFactory> factories;

	
	//constr
	
	public BuilderSesion setComunicador(Comunicador comunicador) {
		 this.comunicador = comunicador;
		 return this;
	}

	public BuilderSesion setParser(MensajeParser parser) {
		 this.parser = parser;
		 return this;
	}
	public BuilderSesion setFactories(Map<String, ControladorFactory> factories) {
    this.factories = factories;
    return this;
}
	//La Sesion llama a locator.obtener(mensaje.getRecurso())
public Sesion build() {
	ControllerLocator locator = new ControllerLocator();

	//for con map - usa keyset para devolver los pares
	//cada recurso se enlaza con la factory
	for (String recurso : factories.keySet()) {
		
		//controlador es abstracta y la factory tiene metodo crear que revuelve 
		//controlador por el supplier 
		 Controlador controlador = factory.crear();
		 //se registra cada recurso
		 locator.registrar(recurso, controlador);
	}
   // locator.registrar("auto", factory.crear());
    return new Sesion(comunicador, locator, parser);
}
}
