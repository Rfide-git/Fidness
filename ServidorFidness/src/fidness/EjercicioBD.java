/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidness;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author ramon
 */
public class EjercicioBD {
    
    public boolean registrar(String nombre, String descripcion, String instrucciones, String categoria, String contrasena) throws SQLException {
        if (nombre.trim().isEmpty() || descripcion.trim().isEmpty() || instrucciones.trim().isEmpty()) {
            return false;
        }

        String sql = "INSERT INTO ejercicios (nombre, descripcion, instrucciones, id_categoria) SELECT ?, ?, ?, id FROM categorias WHERE nombre = ?";

        try (Connection conexion = ConexionBD.conectar(contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql)) {
            consulta.setString(1, nombre.trim());
            consulta.setString(2, descripcion.trim());
            consulta.setString(3, instrucciones.trim());
            consulta.setString(4, categoria);
            return consulta.executeUpdate() == 1;
        }
    }

    public ArrayList<String> consultar(String contrasena) throws SQLException {
        String sql = "SELECT e.id, e.nombre, e.descripcion, e.instrucciones, c.nombre, c.descripcion FROM ejercicios e JOIN categorias c ON e.id_categoria = c.id ORDER BY e.id";
        ArrayList<String> datos = new ArrayList<>();

        try (Connection conexion = ConexionBD.conectar(contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {
            while (resultado.next()) {
                for (int i = 1; i <= 6; i++) {
                    datos.add(resultado.getString(i));
                }
            }
        }
        return datos;
    }
}
