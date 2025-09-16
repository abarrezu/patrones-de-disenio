package com.biblioteca.application.usecase;

import com.biblioteca.domain.model.Libro;
import com.biblioteca.domain.port.LibroRepository;
import com.biblioteca.domain.port.NotificationService;
import java.util.Optional;

/**
 * Caso de uso para devolver un libro
 */
public class DevolverLibroUseCase {
    private final LibroRepository libroRepository;
    private final NotificationService notificationService;
    
    public DevolverLibroUseCase(LibroRepository libroRepository, NotificationService notificationService) {
        this.libroRepository = libroRepository;
        this.notificationService = notificationService;
    }
    
    public Libro ejecutar(Long libroId) {
        Optional<Libro> libroOpt = libroRepository.findById(libroId);
        
        if (libroOpt.isEmpty()) {
            throw new IllegalArgumentException("Libro no encontrado con ID: " + libroId);
        }
        
        Libro libro = libroOpt.get();
        libro.devolver();
        
        // Guardar el libro actualizado
        Libro libroActualizado = libroRepository.save(libro);
        
        // Notificar usando Observer pattern
        notificationService.notificarDevolucion(libro);
        
        return libroActualizado;
    }
}
