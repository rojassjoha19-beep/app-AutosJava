package Sesiones;

import java.util.HashMap;
import java.util.Map;

public class DatosSesion {
    private String nombreCliente;
    private final Map<String, Object> atributos;

    public DatosSesion() {
        this.atributos = new HashMap<>();
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public void guardar(String clave, Object valor) {
        atributos.put(clave, valor);
    }

    public Object obtener(String clave) {
        return atributos.get(clave);
    }
}