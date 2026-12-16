/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidness;

/**
 *
 * @author ramon
 */
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class Pruebaconexion {
   
    public static void main(String[] args) {

        JPasswordField campo = new JPasswordField();

        int opcion = JOptionPane.showConfirmDialog(null, campo, "Contraseña de MySQL", JOptionPane.OK_CANCEL_OPTION);

        if (opcion == JOptionPane.OK_OPTION) {

            String contrasena = new String(campo.getPassword());

            try {

                Connection conexion = ConexionBD.conectar(contrasena);
                conexion.close();

                JOptionPane.showMessageDialog(null, "Conexión con MySQL realizada correctamente.");

            } catch (SQLException e) {

                JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
            }
        }
    }
    
}
