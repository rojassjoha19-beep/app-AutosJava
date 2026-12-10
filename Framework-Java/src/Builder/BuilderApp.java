package Builder;

import Controladores.Controlador;
import Factory.ControladorFactory;
import java.util.function.Supplier;

public class BuilderApp {

	
	 private ControladorFactory factory;
	public BuilderApp controlador(Supplier<Controlador> controladorSupplier) {
		this.factory = new 	ControladorFactory(controladorSupplier);
		return this;
		
		
	}


	
	//private Modelo es el mismo 
//private ContenedorAutos cont;
// Crear una instancia del controlador utilizando el Supplier

	// private serian con serviceL Y FACTORY?
}
