package com.biblioteca.domain.port;

import com.biblioteca.domain.model.Libro;

/**
 * Puerto para notificaciones (patrón Observer)
 */
public interface NotificationService {
    void notificarPrestamo(Libro libro);
    void notificarDevolucion(Libro libro);
    void addObserver(LibroObserver observer);
    void removeObserver(LibroObserver observer);
}
