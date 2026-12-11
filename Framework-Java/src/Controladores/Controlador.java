package Controladores;
import Parser.Mensaje;
import Sesiones.Contexto;

public abstract class Controlador{
	
	public abstract String ProcesarMensaje(Mensaje mensajee, Contexto contextoSesion);

}

