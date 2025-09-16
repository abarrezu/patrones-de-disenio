package com.biblioteca.domain.service;

import com.biblioteca.domain.model.Libro;

/**
 * Validador específico para autor
 */
public class AutorValidator extends LibroValidator {
    
    @Override
    protected void doValidate(Libro libro) {
        if (libro.getAutor() == null || libro.getAutor().trim().isEmpty()) {
            throw new IllegalArgumentException("El autor del libro no puede estar vacío");
        }
        
        if (libro.getAutor().length() > 100) {
            throw new IllegalArgumentException("El nombre del autor no puede exceder 100 caracteres");
        }
        
        // Validación adicional: no debe contener números
        if (libro.getAutor().matches(".*\\d.*")) {
            throw new IllegalArgumentException("El nombre del autor no debe contener números");
        }
    }
}
