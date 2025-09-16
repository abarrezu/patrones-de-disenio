package com.biblioteca.infrastructure.adapter;

import com.biblioteca.domain.model.Libro;
import com.biblioteca.domain.port.LibroObserver;
import com.biblioteca.domain.port.NotificationService;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Implementación del servicio de notificaciones usando patrón Observer
 */
public class NotificationServiceImpl implements NotificationService {
    private final List<LibroObserver> observers = new ArrayList<>();
    private static final Logger LOGGER = Logger.getLogger(NotificationServiceImpl.class.getName());
    
    @Override
    public void notificarPrestamo(Libro libro) {
        LOGGER.info("Notificando préstamo del libro: " + libro.getTitulo());
        for (LibroObserver observer : observers) {
            try {
                observer.onLibroPrestado(libro);
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Error al notificar observer sobre préstamo", e);
            }
        }
    }
    
    @Override
    public void notificarDevolucion(Libro libro) {
        LOGGER.info("Notificando devolución del libro: " + libro.getTitulo());
        for (LibroObserver observer : observers) {
            try {
                observer.onLibroDevuelto(libro);
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Error al notificar observer sobre devolución", e);
            }
        }
    }
    
    @Override
    public void addObserver(LibroObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
            LOGGER.info("Observer agregado: " + observer.getClass().getSimpleName());
        }
    }
    
    @Override
    public void removeObserver(LibroObserver observer) {
        if (observers.remove(observer)) {
            LOGGER.info("Observer removido: " + observer.getClass().getSimpleName());
        }
    }
}
