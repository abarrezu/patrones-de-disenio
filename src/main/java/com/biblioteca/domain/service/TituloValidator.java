package com.biblioteca.domain.service;

import com.biblioteca.domain.model.Libro;

/**
 * Validador específico para título
 */
public class TituloValidator extends LibroValidator {
    
    @Override
    protected void doValidate(Libro libro) {
        if (libro.getTitulo() == null || libro.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("El título del libro no puede estar vacío");
        }
        
        if (libro.getTitulo().length() > 200) {
            throw new IllegalArgumentException("El título del libro no puede exceder 200 caracteres");
        }
    }
}
