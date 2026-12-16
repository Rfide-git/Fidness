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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioBD {
   
    public String iniciarSesion(String usuario, String clave, String contrasena) throws SQLException {

        String sql = "SELECT nombre FROM usuarios WHERE nombre_usuario = ? AND contrasena_hash = SHA2(?, 256)";

        try (Connection conexion = ConexionBD.conectar(contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, usuario);
            consulta.setString(2, clave);

            try (ResultSet resultado = consulta.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getString("nombre");
                }
            }
        }

        return null;
    }
    
}
