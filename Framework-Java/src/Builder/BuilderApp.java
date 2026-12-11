package Builder;

import Controladores.Controlador;
import Factory.ControladorFactory;
import java.util.function.Supplier;
import java.util.Collections;
import java.util.Map;

public class BuilderApp {

	//usamos un diccionario de factories para escalar a la posibilidad 
	//de mas controladores, ej controladorAutos , Controlador Cuestionario 
	
	private Map<String, ControladorFactory> factories = new HashMap<>();

	//private ControladorFactory factory;
	
	//recurso obtenido del mensaje parseado- indica quien hace la accion 
	//Supplier para indicar que debera crearse cuando se llame al builderApp 
	
	public BuilderApp controlador(String recurso,Supplier<Controlador> controladorSupplier) {
	//	this.factory = new 	ControladorFactory(controladorSupplier);
		
		
			//if (recurso == null || recurso.isBlank()) {
				//throw new IllegalArgumentException("El recurso no puede estar vacio");
			//}
			//if (controladorSupplier == null) {
				//throw new IllegalArgumentException("Falta el supplier del controlador para: " + recurso);
			//}

			String clave = recurso;
			
			//verifica que la clave no exista 
			if (factories.get(clave) != null) {
				//ver excepcion 
				//throw new IllegalStateException("Ya hay un controlador registrado para: " + clave);
			}
			
			//put segun la clave "elige" el controlador 
			
		//Supplier cuando se llame su metodo .get() se ejecuta y se crea el Supplier
	//---------en "main" 		
//En () -> new AutoControlador(contenedor), 
			//El controlador se crea recién cuando se llama a get().
//el metodo controlador recibira el recurso "auto" y el controladorSuplier

//Crea una factory y le pasa la lambda. La factory la guarda en su atributo.

//luego se llama a a factory.crear(), la factory ejecuta controladorSupplier.get()
			//En ese momento se ejecuta :
//new AutoControlador(contenedor) y se devuelve el controlador nuevo.
			factories.put(clave, new ControladorFactory(controladorSupplier));
			return this;
		}
	


	//devolver una copia de todas las factories 


	public Map<String, ControladorFactory> getFactories() {
	return Map.copyOf(factories);
}
	//armar todas las factories o armar segun la pedida por session ??
	
	//private Modelo es el mismo 
//private ContenedorAutos cont;
// Crear una instancia del controlador utilizando el Supplier

	// private serian con serviceL Y FACTORY?
}
