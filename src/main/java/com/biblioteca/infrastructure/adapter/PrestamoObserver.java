package com.biblioteca.infrastructure.adapter;

import com.biblioteca.domain.model.Libro;
import com.biblioteca.domain.port.LibroObserver;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Observador concreto para notificaciones de préstamos
 */
public class PrestamoObserver implements LibroObserver {
    private static final Logger LOGGER = Logger.getLogger(PrestamoObserver.class.getName());
    
    @Override
    public void onLibroPrestado(Libro libro) {
        if (LOGGER.isLoggable(Level.INFO)) {
            LOGGER.info(String.format("📚 PRÉSTAMO REALIZADO - Libro: '%s' de %s ha sido prestado", 
                    libro.getTitulo(), libro.getAutor()));
        }
        
        // Aquí podrían implementarse otras acciones como:
        // - Enviar email
        // - Registrar en log de auditoría
        // - Actualizar estadísticas
    }
    
    @Override
    public void onLibroDevuelto(Libro libro) {
        if (LOGGER.isLoggable(Level.INFO)) {
            LOGGER.info(String.format("📖 DEVOLUCIÓN REALIZADA - Libro: '%s' de %s ha sido devuelto", 
                    libro.getTitulo(), libro.getAutor()));
        }
        
        // Aquí podrían implementarse otras acciones como:
        // - Calcular multas si aplica
        // - Enviar confirmación de devolución
        // - Actualizar disponibilidad
    }
}
