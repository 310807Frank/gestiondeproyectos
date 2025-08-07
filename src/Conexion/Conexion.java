/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Conexion;
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    
    public static Connection getConexion() throws Exception {
        // Tu código de conexión aquí
        String url = "jdbc:sqlserver://localhost:1433;databaseName=GestionProyectos;encrypt=true;trustServerCertificate=true";
        String usuario = "sa";
        String password = "1234";
        
        return DriverManager.getConnection(url, usuario, password);
    }
}