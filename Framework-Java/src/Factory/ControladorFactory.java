package Factory;
import Controladores.Controlador;
import java.util.function.Supplier;

public class ControladorFactory{
    
    private Supplier<Controlador> controladorSupplier;

    public ControladorFactory(Supplier<Controlador> controladorSupplier) {
        this.controladorSupplier = controladorSupplier;
    }   

    public Controlador crear() {
        return controladorSupplier.get(); // crea una nueva instancia del controlador utilizando el Supplier
    }
}
