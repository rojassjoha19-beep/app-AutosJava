package Builder;

import Controladores.Controlador;
import Factory.ControladorFactory;
import java.util.function.Supplier;

public class BuilderApp {
	//private ContenedorAutos cont;
	
	// private serian con serviceL Y FACTORY?
	 private ControladorFactory factory;
	public BuilderApp controlador(Supplier<Controlador> controladorSupplier) {
		// Crear una instancia del controlador utilizando el Supplier
		this.factory = new 	ControladorFactory(controladorSupplier);
		return this;
		
		
	}
	
	//private Modelo es el mismo 
	
}
