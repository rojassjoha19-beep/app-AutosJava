package Mains;

import java.net.Socket;
import java.util.Scanner;
import Comunicadores.ComunicadorSocket;

public class ClientePrueba {
    public static void main(String[] args) throws Exception {
        try (Socket socket = new Socket("localhost", 8080);
             ComunicadorSocket comunicador = new ComunicadorSocket(socket);
             Scanner teclado = new Scanner(System.in)) {

            Thread receptor = new Thread(() -> {
                String respuesta;
                while ((respuesta = comunicador.Recibe()) != null) {
                    System.out.println(respuesta);
                }
            });
            receptor.setDaemon(true);
            receptor.start();

            while (teclado.hasNextLine()) {
                String linea = teclado.nextLine();
                comunicador.Envia(linea);
                if (linea.equalsIgnoreCase("desconectar")
                        || linea.equalsIgnoreCase("salir")
                        || linea.equalsIgnoreCase("exit")) {
                    Thread.sleep(250);
                    break;
                }
            }
        }
    }
}