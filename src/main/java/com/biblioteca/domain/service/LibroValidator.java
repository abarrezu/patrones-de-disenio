package com.biblioteca.domain.service;

import com.biblioteca.domain.model.Libro;

/**
 * Patrón Chain of Responsibility - Validador base
 */
public abstract class LibroValidator {
    protected LibroValidator nextValidator;
    
    public void setNext(LibroValidator nextValidator) {
        this.nextValidator = nextValidator;
    }
    
    public void validate(Libro libro) {
        doValidate(libro);
        if (nextValidator != null) {
            nextValidator.validate(libro);
        }
    }
    
    protected abstract void doValidate(Libro libro);
}
