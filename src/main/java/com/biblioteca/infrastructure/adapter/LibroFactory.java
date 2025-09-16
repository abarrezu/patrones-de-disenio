package com.biblioteca.infrastructure.adapter;

import com.biblioteca.domain.model.*;

/**
 * Patrón Factory Method - Factory base para crear libros
 */
public abstract class LibroFactory {
    
    public abstract Libro crearLibro(Long id, String titulo, String autor, FormatoLibro formato);
    
    // Template method que usa el factory method
    public Libro crearLibroCompleto(Long id, String titulo, String autor, FormatoLibro formato) {
        // Lógica común para todos los libros
        return crearLibro(id, titulo, autor, formato);
    }
}
