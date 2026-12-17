package Contenedores;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import Modelos.Partida;
import Modelos.Pregunta;

public class ContenedorHistorial {
    private final List<Partida> partidas = new ArrayList<>();

    public synchronized void registrarPartida(Partida partidaNueva) {
        partidas.add(partidaNueva);
    }

    public synchronized int cantPartidasDe(String jugador) {
        int cont = 0;
        for (Partida partida : partidas) {
            if (partida.getNombreJugador().equalsIgnoreCase(jugador)) {
                cont++;
            }
        }
        return cont;
    }

    public synchronized String cantidadInsigniasDeJugador(String jugador) {
        Map<String, Integer> conteo = new HashMap<>();
        for (Partida partida : partidas) {
            if (partida.getNombreJugador().equalsIgnoreCase(jugador)) {
                for (String categoria : partida.getInsignias()) {
                    conteo.put(categoria, conteo.getOrDefault(categoria, 0) + 1);
                }
            }
        }
        StringBuilder sb = new StringBuilder("Insignias de ").append(jugador).append(":\n");
        int total = 0;
        for (String categoria : Pregunta.getCategorias()) {
            int cantidad = conteo.getOrDefault(categoria, 0);
            sb.append(categoria).append(": ").append(cantidad).append("\n");
            total += cantidad;
        }
        sb.append("Total: ").append(total);
        return sb.toString();
    }

    public synchronized String rankingJugadores(int cantidad) {
        if (partidas.isEmpty()) {
            return "Todavía no hay partidas finalizadas.";
        }
        Map<String, Integer> puntajes = new HashMap<>();
        for (Partida p : partidas) {
            puntajes.put(p.getNombreJugador(),
                    puntajes.getOrDefault(p.getNombreJugador(), 0) + p.getPuntajeTotal());
        }

        List<Map.Entry<String, Integer>> lista = new ArrayList<>(puntajes.entrySet());
        lista.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        int limite = Math.min(cantidad, lista.size());
        StringBuilder sb = new StringBuilder("=== Ranking de Jugadores ===\n");
        for (int i = 0; i < limite; i++) {
            Map.Entry<String, Integer> e = lista.get(i);
            sb.append(i + 1).append(") ").append(e.getKey())
              .append(" - ").append(e.getValue()).append(" pts\n");
        }
        return sb.toString();
    }
}