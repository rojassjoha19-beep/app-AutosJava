package Mains;
import Builder.BuilderSesion;
import Comunicadores.ComunicadorConsola;
import Contenedores.ContenedorAutos;
import Controladores.AutoControlador;
import Factory.ControladorFactory;
import Parser.MensajeParser;
import Sesiones.Sesion;

public class Main {

    public static void main(String[] args) {
    	
		//builder services
    	
    	//builder.build; sesion.run();
    	 
         ContenedorAutos contenedor = new ContenedorAutos();
		ControladorFactory factory = new ControladorFactory(() -> new AutoControlador(contenedor));

		 //builder app
    	
         
    	 Sesion sesionInicial = new BuilderSesion()
        .setComunicador(new ComunicadorConsola())
        .setParser(new MensajeParser())
        .setFactory(factory)
        .build();
    		
    	 
    	// StringBuilder sb = new StringBuilder();
    	 
    	// sb.append("ho");
    	// sb.append("la");
    	// String s = sb.toString();
    	 //o con factory 
        

       //main -> builder app -> buildersesion, builder locator .... crear sesion factory para crear controladores . 
      //agregar pregunta con factory 
    	 
    	 sesionInicial.run();
    }
}