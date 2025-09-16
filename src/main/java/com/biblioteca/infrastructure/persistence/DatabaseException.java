package com.biblioteca.infrastructure.persistence;

/**
 * Excepción personalizada para errores de base de datos
 */
public class DatabaseException extends RuntimeException {
    public DatabaseException(String message) {
        super(message);
    }
    
    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }
}
