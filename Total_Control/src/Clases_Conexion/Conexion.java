/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases_Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author jonat
 */
public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/db_totalcontrol";
    private static final String USER = "root"; 
    private static final String PASS = "123456"; 

    public static Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Error de Conexión: " + e.getMessage());
            return null;
        }
    }
}
