/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidness;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author ramon
 */
public class RutinaBD {
    
    public boolean guardarRutina(String nombre, String usuario, ArrayList<Integer> ejercicios, String contrasena) throws SQLException {

        if (nombre.trim().isEmpty() || ejercicios.isEmpty()) {
            return false;
        }

        String sqlRutina = "INSERT INTO rutinas (nombre, id_usuario) SELECT ?, id FROM usuarios WHERE nombre_usuario = ?";

        String sqlEjercicio = "INSERT INTO rutina_ejercicio (id_rutina, id_ejercicio, posicion) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar(contrasena)) {

            conexion.setAutoCommit(false);

            try {

                int idRutina;

                try (PreparedStatement consulta = conexion.prepareStatement(sqlRutina, Statement.RETURN_GENERATED_KEYS)) {

                    consulta.setString(1, nombre.trim());
                    consulta.setString(2, usuario);

                    if (consulta.executeUpdate() == 0) {
                        conexion.rollback();
                        return false;
                    }

                    try (ResultSet resultado = consulta.getGeneratedKeys()) {

                        if (resultado.next()) {
                            idRutina = resultado.getInt(1);
                        } else {
                            conexion.rollback();
                            return false;
                        }
                    }
                }

                try (PreparedStatement consulta = conexion.prepareStatement(sqlEjercicio)) {

                    for (int i = 0; i < ejercicios.size(); i++) {

                        consulta.setInt(1, idRutina);
                        consulta.setInt(2, ejercicios.get(i));
                        consulta.setInt(3, i + 1);

                        consulta.executeUpdate();
                    }
                }

                conexion.commit();

                return true;

            } catch (SQLException e) {

                conexion.rollback();
                throw e;
            }
        }
    }
    
    public ArrayList<String[]> consultarRutinas(String usuario, String contrasena) throws SQLException {

        ArrayList<String[]> rutinas = new ArrayList<>();

        String sql = "SELECT r.id, r.nombre FROM rutinas r JOIN usuarios u ON r.id_usuario = u.id WHERE u.nombre_usuario = ? ORDER BY r.id";

        try (Connection conexion = ConexionBD.conectar(contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, usuario);

            try (ResultSet resultado = consulta.executeQuery()) {

                while (resultado.next()) {

                    String[] rutina = new String[2];

                    rutina[0] = resultado.getString("id");
                    rutina[1] = resultado.getString("nombre");

                    rutinas.add(rutina);
                }
            }
        }

        return rutinas;
    }
    public String consultarDetalleRutina(int idRutina, String usuario, String contrasena) throws SQLException {

        String detalle = "";

        String sql = "SELECT r.nombre AS rutina, e.nombre AS ejercicio, c.nombre AS categoria, e.descripcion, e.instrucciones, re.posicion "
                + "FROM rutinas r "
                + "JOIN usuarios u ON r.id_usuario = u.id "
                + "JOIN rutina_ejercicio re ON r.id = re.id_rutina "
                + "JOIN ejercicios e ON re.id_ejercicio = e.id "
                + "JOIN categorias c ON e.id_categoria = c.id "
                + "WHERE r.id = ? AND u.nombre_usuario = ? "
                + "ORDER BY re.posicion";

        try (Connection conexion = ConexionBD.conectar(contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, idRutina);
            consulta.setString(2, usuario);

            try (ResultSet resultado = consulta.executeQuery()) {

                while (resultado.next()) {

                    if (detalle.isEmpty()) {

                        detalle = "FIDNESS\n";
                        detalle += "Rutina: " + resultado.getString("rutina") + "\n";
                        detalle += "Usuario: " + usuario + "\n";
                        detalle += "----------------------------------------\n\n";
                    }

                    detalle += resultado.getInt("posicion") + ". " + resultado.getString("ejercicio") + "\n";
                    detalle += "Categoría: " + resultado.getString("categoria") + "\n";
                    detalle += "Descripción: " + resultado.getString("descripcion") + "\n";
                    detalle += "Instrucciones: " + resultado.getString("instrucciones") + "\n\n";
                }
            }
        }

        return detalle;
    }
}
