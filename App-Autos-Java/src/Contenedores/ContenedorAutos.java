package Contenedores;

import java.util.ArrayList;
import Modelos.Auto;

public class ContenedorAutos {
    private final ArrayList<Auto> listaAutos = new ArrayList<>();

    public void AgregarAuto(Auto nuevoAuto) {
        listaAutos.add(nuevoAuto);
    }

    public Auto BuscarAutosXPatente(String patente) {
        return listaAutos.stream()
                .filter(a -> a.getPatente().equalsIgnoreCase(patente))
                .findFirst()
                .orElse(null);
    }

    public boolean EditarVelocidadAuto(int velocidadNueva, String patente) {
        Auto auto = BuscarAutosXPatente(patente);
        if (auto != null) {
            auto.setVelocidad(velocidadNueva);
            return true;
        }
        return false;
    }

    public String ObtenerListado() {
        if (listaAutos.isEmpty()) {
            return "No hay autos cargados.";
        }
        StringBuilder sb = new StringBuilder("Lista de autos:\n");
        listaAutos.forEach(a -> sb.append(a.getPatente())
                .append(" - ")
                .append(a.getVelocidad())
                .append(" km/h (Alta por: ")
                .append(a.getCreadoPor())
                .append(")\n"));
        return sb.toString();
    }
}