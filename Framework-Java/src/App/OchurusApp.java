package App;
import Builder.BuilderSesion;
import Factory.ComunicadorFactory;
import Factory.ControladorFactory;
import Interfaces.Comunicador;
import Parser.MensajeParser;
import Sesiones.Sesion;
import java.util.Map;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class OchurusApp implements Runnable {

    private final Map<String, ControladorFactory> factories;
    private final MensajeParser parser;
    private final boolean consola;
    private final int puerto;

    public OchurusApp(Map<String, ControladorFactory> factories,
                        MensajeParser parser, boolean consola, int puerto) {
        this.factories = factories;
        this.parser = parser;
        this.consola = consola;
        this.puerto = puerto;
    }
    @Override
    public void run() {
        if (consola) {
           correrConsola();
        } else {
            correrSockets();
        }
    }

    private void correrConsola() {
        Sesion sesion = new BuilderSesion()
        		//antes new ComunicadorConsola()
                .setComunicador(ComunicadorFactory.crearConsola())
                .setParser(parser)
                .setFactories(factories)
                .build();
        sesion.run();
    }

    private void correrSockets() {
    	
    try (ServerSocket servidor = new ServerSocket(puerto)) {
        System.out.println("Servidor escuchando en el puerto " + puerto);

        while (true) {
            try {
                Socket socket = servidor.accept();
                
                Comunicador comunicador = ComunicadorFactory.crearSocket(socket);

                Sesion sesion = new BuilderSesion()
                        .setComunicador(comunicador)
                        .setParser(parser)
                        .setFactories(factories)
                        .build();

                //Le pasa al hilo sesion porque esta imlmenta runable. ese hilo ejecuta sesion.run
                new Thread(sesion).start();
            } catch (IOException e) {
                System.out.println("Error con un cliente: " + e.getMessage());
            }
        }
    } catch (IOException e) {
        System.out.println("No se pudo abrir el puerto " + puerto + ": " + e.getMessage());
    }
}

}
