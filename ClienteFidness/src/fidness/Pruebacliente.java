/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidness;

import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author ramon
 */
public class Pruebacliente {
    
    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        try {

            String respuesta = cliente.probarConexion();

            JOptionPane.showMessageDialog(null, respuesta);

        } catch (IOException e) {

            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
        }
    }
    
}
