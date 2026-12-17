package Factory;

import java.io.IOException;
import java.net.Socket;

import Comunicadores.ComunicadorConsola;
import Comunicadores.ComunicadorSocket;
import Comunicadores.ComunicadorWeb;
import Interfaces.Comunicador;

public class ComunicadorFactory {

    public static Comunicador crearConsola() {
        return new ComunicadorConsola();
    }

    public static Comunicador crearSocket(Socket socket) throws IOException {
        return new ComunicadorSocket(socket);
    }

    public static ComunicadorWeb crearWeb() {
        return new ComunicadorWeb();
    }
}