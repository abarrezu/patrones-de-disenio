package com.biblioteca.infrastructure.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Patrón Singleton para la conexión a la base de datos H2
 * Nota: El patrón Singleton es requerido por el ejercicio
 */
public class DatabaseConnection {
    private static volatile DatabaseConnection instance;
    private Connection connection;
    private static final String DB_URL = "jdbc:h2:mem:biblioteca;DB_CLOSE_DELAY=-1";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "biblioteca123"; // Password por seguridad
    private static final Logger LOGGER = Logger.getLogger(DatabaseConnection.class.getName());
    
    private DatabaseConnection() {
        try {
            this.connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            initializeDatabase();
        } catch (SQLException e) {
            throw new DatabaseException("Error al establecer conexión con la base de datos", e);
        }
    }
    
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }
    
    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            }
            return connection;
        } catch (SQLException e) {
            throw new DatabaseException("Error al obtener conexión a la base de datos", e);
        }
    }
    
    private void initializeDatabase() {
        try (Statement stmt = connection.createStatement()) {
            String createTableSQL = """
                CREATE TABLE IF NOT EXISTS libros (
                    id BIGINT PRIMARY KEY,
                    titulo VARCHAR(200) NOT NULL,
                    autor VARCHAR(100) NOT NULL,
                    tipo VARCHAR(20) NOT NULL,
                    formato VARCHAR(20) NOT NULL,
                    estado VARCHAR(20) NOT NULL
                )
                """;
            stmt.execute(createTableSQL);
        } catch (SQLException e) {
            throw new DatabaseException("Error al inicializar la base de datos", e);
        }
    }
    
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al cerrar la conexión", e);
        }
    }
}
