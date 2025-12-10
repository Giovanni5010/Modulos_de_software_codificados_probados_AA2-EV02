package com.seguridadtech.usuarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Date;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3307/seguritech_v1?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "seguri_user";
    private static final String PASS = "SeguriTech123!";

    public static Connection conectar() {
        Connection conexion = null;
        try {
            // Cargar el driver explícitamente
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            conexion = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("[" + new Date() + "] ✓ Conexión exitosa a la base de datos.");
            
        } catch (ClassNotFoundException e) {
            System.err.println("[" + new Date() + "] ✗ ERROR - Driver MySQL no encontrado: " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("[" + new Date() + "] ✗ ERROR CRÍTICO - No se pudo conectar a BD: " + e.getMessage());
            e.printStackTrace();
        }
        
        return conexion;
    }
}