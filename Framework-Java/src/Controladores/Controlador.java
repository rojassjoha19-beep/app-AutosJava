package Controladores;

import Parser.Mensaje;
import Sesiones.DatosSesion;

public abstract class Controlador {
    public abstract String ProcesarMensaje(Mensaje mensajee, DatosSesion datosSesion);
}