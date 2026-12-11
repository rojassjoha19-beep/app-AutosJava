package Factory;

import java.util.function.Supplier;
import Controladores.Controlador;

public class ControladorFactory {
    private final Supplier<Controlador> controladorSupplier;

    public ControladorFactory(Supplier<Controlador> controladorSupplier) {
        this.controladorSupplier = controladorSupplier;
    }

    public Controlador crear() {
        return controladorSupplier.get();
    }
}