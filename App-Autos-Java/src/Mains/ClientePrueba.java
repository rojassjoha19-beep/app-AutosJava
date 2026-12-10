package Mains;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClientePrueba {
    public static void main(String[] args) throws Exception {
        try (Socket socket = new Socket("localhost", 8080);
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner teclado = new Scanner(System.in)) {

            // Hilo secundario para imprimir lo que responde el servidor apenas llega
            Thread lector = new Thread(() -> {
                try {
                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        System.out.println("[SERVIDOR] " + linea);
                    }
                } catch (Exception ignored) {
                }
            });
            lector.setDaemon(true);
            lector.start();

            while (teclado.hasNextLine()) {
                String msg = teclado.nextLine();
                salida.println(msg);
                if (msg.equalsIgnoreCase("desconectar") || msg.equalsIgnoreCase("salir")) {
                    break;
                }
            }
        }
    }
}