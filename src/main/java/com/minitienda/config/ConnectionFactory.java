package com.minitienda.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Factory para crear conexiones a la base de datos
 * Lee la configuración desde application.properties
 * Patrón Singleton para gestión centralizada de conexiones
 */
public class ConnectionFactory {
    
    private static Properties properties = new Properties();
    
    // Bloque estático para cargar propiedades al inicio
    static {
        try (InputStream input = ConnectionFactory.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {
            
            if (input == null) {
                System.err.println("No se encontró application.properties");
            } else {
                properties.load(input);
            }
        } catch (IOException e) {
            System.err.println("Error al cargar application.properties: " + e.getMessage());
        }
    }
    
    /**
     * Obtiene una conexión a la base de datos
     * @return Connection activa
     * @throws SQLException si no puede conectar
     */
    public static Connection getConnection() throws SQLException {
        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.user");
        String password = properties.getProperty("db.password");
        String driver = properties.getProperty("db.driver");
        
        try {
            // Cargar el driver JDBC
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC no encontrado: " + driver, e);
        }
        
        return DriverManager.getConnection(url, user, password);
    }
    
    /**
     * Método para verificar la conexión (útil para pruebas)
     */
    public static boolean verificarConexion() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Error al verificar conexión: " + e.getMessage());
            return false;
        }
    }
}