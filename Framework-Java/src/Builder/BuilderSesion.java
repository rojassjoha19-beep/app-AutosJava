package Builder;
import Sesiones.Sesion;
import Interfaces.Comunicador;
import Controladores.ControllerLocator;
import Factory.ControladorFactory;
import Parser.MensajeParser;


public class BuilderSesion {
	
	private Comunicador comunicador ;
	private MensajeParser parser;
	private ControladorFactory factory;

	//constr
	
	public BuilderSesion setComunicador(Comunicador comunicador) {
		 this.comunicador = comunicador;
		 return this;
	}

	public BuilderSesion setParser(MensajeParser parser) {
		 this.parser = parser;
		 return this;
	}
	public BuilderSesion setFactory(ControladorFactory factory) {
    this.factory = factory;
    return this;
}
public Sesion build() {
    ControllerLocator locator = new ControllerLocator();
    locator.registrar("auto", factory.crear());
    return new Sesion(comunicador, locator, parser);
}
}
