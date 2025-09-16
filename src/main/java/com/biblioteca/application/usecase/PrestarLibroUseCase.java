package com.biblioteca.application.usecase;

import com.biblioteca.domain.model.Libro;
import com.biblioteca.domain.model.LibroAdapter;
import com.biblioteca.domain.model.PrestamoDecorator;
import com.biblioteca.domain.port.LibroRepository;
import com.biblioteca.domain.port.NotificationService;
import java.util.Optional;

/**
 * Caso de uso para prestar un libro con notificaciones
 */
public class PrestarLibroUseCase {
    private final LibroRepository libroRepository;
    private final NotificationService notificationService;
    
    public PrestarLibroUseCase(LibroRepository libroRepository, NotificationService notificationService) {
        this.libroRepository = libroRepository;
        this.notificationService = notificationService;
    }
    
    public PrestamoDecorator ejecutar(Long libroId, String usuario) {
        Optional<Libro> libroOpt = libroRepository.findById(libroId);
        
        if (libroOpt.isEmpty()) {
            throw new IllegalArgumentException("Libro no encontrado con ID: " + libroId);
        }
        
        Libro libro = libroOpt.get();
        
        if (!libro.puedeSerPrestado()) {
            throw new IllegalStateException("El libro no está disponible para préstamo");
        }
        
        // Usar Decorator para añadir funcionalidad de préstamo
        LibroAdapter adapter = new LibroAdapter(libro);
        PrestamoDecorator prestamoDecorator = new PrestamoDecorator(adapter);
        
        // Realizar el préstamo
        prestamoDecorator.prestarA(usuario);
        
        // Guardar el libro actualizado
        libroRepository.save(libro);
        
        // Notificar usando Observer pattern
        notificationService.notificarPrestamo(libro);
        
        return prestamoDecorator;
    }
}
