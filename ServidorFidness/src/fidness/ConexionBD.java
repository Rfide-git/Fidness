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
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
    public static Connection conectar(String contrasena) throws SQLException {

        String url = "jdbc:mysql://localhost:3306/fidness";
        String usuario = "root";

        return DriverManager.getConnection(url, usuario, contrasena);
    }
    
}
