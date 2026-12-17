package Controladores;

import Contenedores.ContenedorHistorial;
import Contenedores.ContenedorPreguntas;
import Parser.Mensaje;
import Sesiones.Contexto;

public class ControladorReportes extends Controlador {
    private final ContenedorHistorial historial;
    private final ContenedorPreguntas preguntas;

    public ControladorReportes(ContenedorHistorial historial, ContenedorPreguntas preguntas) {
        this.historial = historial;
        this.preguntas = preguntas;
    }

    @Override
    public String ProcesarMensaje(Mensaje mensaje, Contexto contexto) {
        String jugador = contexto.getNombreCliente();
        switch (mensaje.getAccion()) {
            case "insignias":
                return historial.cantidadInsigniasDeJugador(jugador);
            case "partidas":
                return jugador + ", jugaste " + historial.cantPartidasDe(jugador) + " partidas.";
            case "preguntas":
                return preguntas.rankingCincoMejores();
            case "peores":
                return preguntas.rankingCincoPeores();
            case "ranking":
                return historial.rankingJugadores(5);
            default:
                return "Accion no reconocida. Validas: insignias, partidas, preguntas, peores, ranking";
        }
    }
}