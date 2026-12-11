package Builder;

import java.util.HashMap;
import java.util.Map;
import Controladores.Controlador;
import Controladores.ControllerLocator;
import Factory.ControladorFactory;
import Interfaces.Comunicador;
import Parser.MensajeParser;
import Sesiones.Sesion;

public class BuilderSesion {
    private Comunicador comunicador;
    private MensajeParser parser = new MensajeParser();
    private Map<String, ControladorFactory> factories = new HashMap<>();

    public BuilderSesion setComunicador(Comunicador comunicador) {
        this.comunicador = comunicador;
        return this;
    }

    public BuilderSesion setParser(MensajeParser parser) {
        if (parser != null) {
            this.parser = parser;
        }
        return this;
    }

    public BuilderSesion setFactories(Map<String, ControladorFactory> factories) {
        if (factories != null) {
            this.factories = factories;
        }
        return this;
    }

    public Sesion build() {
        ControllerLocator locator = new ControllerLocator();
        for (Map.Entry<String, ControladorFactory> entry : factories.entrySet()) {
            Controlador controlador = entry.getValue().crear();
            locator.registrar(entry.getKey(), controlador);
        }
        return new Sesion(comunicador, locator, parser);
    }
}