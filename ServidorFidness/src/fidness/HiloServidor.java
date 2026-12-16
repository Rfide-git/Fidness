/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidness;

/**
 *
 * @author ramon
 */

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class HiloServidor extends Thread {
    
    private int puerto;
    private JTextArea registro;
    private String contrasena;

    public HiloServidor(int puerto, JTextArea registro, String contrasena) {
        this.puerto = puerto;
        this.registro = registro;
        this.contrasena = contrasena;
    }

    @Override
    public void run() {

        try (ServerSocket servidor = new ServerSocket(puerto)) {

            mostrarMensaje("Servidor iniciado en el puerto " + puerto);

            while (true) {

                Socket cliente = servidor.accept();

                mostrarMensaje("Cliente conectado.");

                HiloCliente hilo = new HiloCliente(cliente, registro, contrasena);
                hilo.start();
            }

        } catch (IOException e) {

            mostrarMensaje("Error del servidor: " + e.getMessage());
        }
    }

    private void mostrarMensaje(String mensaje) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                registro.append(mensaje + "\n");
            }
        });
    }
    
}
