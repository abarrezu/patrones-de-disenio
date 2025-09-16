package com.biblioteca.infrastructure.adapter;

import com.biblioteca.domain.model.*;

/**
 * Patrón Abstract Factory - Factory abstracto para familias de libros
 */
public abstract class AbstractLibroFactory {
    
    public abstract Libro crearLibroFiccion(Long id, String titulo, String autor);
    public abstract Libro crearLibroNoFiccion(Long id, String titulo, String autor);
    
    // Factory method para obtener la factory correcta
    public static AbstractLibroFactory getFactory(FormatoLibro formato) {
        return switch (formato) {
            case FISICO -> new LibroFisicoFactory();
            case DIGITAL -> new LibroDigitalFactory();
        };
    }
}
