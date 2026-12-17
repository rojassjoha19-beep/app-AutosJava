package Modelos;

import java.util.ArrayList;
import java.util.List;

public class Partida {
    private final String nombreJugador;
    private final int cantRespondidas;
    private final int aciertos;
    private final int puntajeTotal;
    private final String modo; // "clasico" o "examen"
    private final List<String> insignias;

    public Partida(String nombreJugador, String modo, int cantRespondidas, int aciertos,
                   int puntajeTotal, List<String> insignias) {
        this.nombreJugador = nombreJugador;
        this.modo = modo;
        this.cantRespondidas = cantRespondidas;
        this.aciertos = aciertos;
        this.puntajeTotal = puntajeTotal;
        this.insignias = (insignias != null) ? new ArrayList<>(insignias) : new ArrayList<>();
    }

    public String getNombreJugador() { return nombreJugador; }
    public int getCantRespondidas() { return cantRespondidas; }
    public int getAciertos() { return aciertos; }
    public int getPuntajeTotal() { return puntajeTotal; }
    public String getModo() { return modo; }
    public List<String> getInsignias() { return new ArrayList<>(insignias); }
    public int getCantidadInsignias() { return insignias.size(); }
    public int getErrores() { return cantRespondidas - aciertos; }

    public boolean aprobo() {
        if (cantRespondidas == 0) {
            return false;
        }
        return (aciertos * 100.0 / cantRespondidas) >= 60;
    }

    @Override
    public String toString() {
        String texto = nombreJugador + " | " + modo + " | " + puntajeTotal + " pts | "
                + aciertos + "/" + cantRespondidas + " aciertos";
        if ("examen".equals(modo)) {
            texto += aprobo() ? " | APROBADO" : " | DESAPROBADO";
        } else if (insignias.isEmpty()) {
            texto += " | sin insignias";
        } else {
            texto += " | insignias: " + String.join(", ", insignias);
        }
        return texto;
    }
}