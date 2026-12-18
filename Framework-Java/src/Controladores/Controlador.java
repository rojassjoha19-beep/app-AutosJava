package Controladores;
import Parser.Mensaje;
import Servicios.ServiceLocator;
import Sesiones.Contexto;

public abstract class Controlador{
	
	private ServiceLocator sl;
	
	
	//		llama a super(sl);
	//		pide el contenedor con getServiceLocator().obtener("preguntas");
	//		lo castea a ContenedorPreguntas y lo guarda en un atributo propio.
	
	public Controlador(ServiceLocator sl) {
		this.sl=sl;
	}
	public abstract String ProcesarMensaje(Mensaje mensajee, Contexto contextoSesion);

	
	protected ServiceLocator getServiceLocator() {
		return this.sl;
	}
	
}

