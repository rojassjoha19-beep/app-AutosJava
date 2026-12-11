package Sesiones;

import java.util.HashMap;
import java.util.Map;

public class Contexto {
	private Map <String , Object> contextos;
	
	
	public Contexto() {
		contextos= new HashMap<>();
		
	}
	
	public void setAtributo(String clave, Object valor) {
		contextos.put(clave, valor);
		
	}
	//Devuelve valor segun la clave 
	public Object getAtributo(String clave) {
		return contextos.get(clave);
	}
	
	
	public void limpiarContexto() {
		contextos.clear();
	}
}

