package Controladores;

import Contenedores.ContenedorAutos;
import Modelos.Auto;
import Parser.Mensaje;
import Sesiones.DatosSesion;
import validador.ValidadorInt;
import validador.ValidadorString;

public class AutoControlador extends Controlador {
    private final ContenedorAutos contenedor;

    public AutoControlador(ContenedorAutos contenedor) {
        this.contenedor = contenedor;
    }

    @Override
    public String ProcesarMensaje(Mensaje mensajee, DatosSesion datosSesion) {
        switch (mensajee.getAccion()) {
            case "alta": {
                String patente = ValidadorString.from(mensajee.getParametro("patente"))
                        .validarLongitud(6, 7)
                        .obtenerValor()
                        .toUpperCase();

                int velocidad = ValidadorInt.from(mensajee.getParametro("velocidad"))
                        .validarFormato()
                        .validarRango(0, 350)
                        .obtenerValor();

                if (contenedor.BuscarAutosXPatente(patente) != null) {
                    return "Error: ya existe un auto con patente " + patente;
                }

                String cliente = datosSesion.getNombreCliente();
                contenedor.AgregarAuto(new Auto(patente, velocidad, cliente));
                return "Auto agregado por " + cliente + ": " + patente;
            }
            case "editar": {
                String patenteEditar = ValidadorString.from(mensajee.getParametro("patente"))
                        .validarLongitud(6, 7)
                        .obtenerValor()
                        .toUpperCase();

                int velocidadNueva = ValidadorInt.from(mensajee.getParametro("velocidad"))
                        .validarFormato()
                        .validarRango(0, 350)
                        .obtenerValor();

                boolean editado = contenedor.EditarVelocidadAuto(velocidadNueva, patenteEditar);
                return editado
                        ? "Auto editado por " + datosSesion.getNombreCliente()
                        : "Error: auto no encontrado";
            }
            case "mostrar": {
                return contenedor.ObtenerListado();
            }
            default:
                return "Error: acción no reconocida (" + mensajee.getAccion() + ")";
        }
    }
}