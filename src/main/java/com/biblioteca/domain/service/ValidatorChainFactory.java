package com.biblioteca.domain.service;

/**
 * Factory para crear la cadena de validadores
 */
public class ValidatorChainFactory {
    
    public static LibroValidator createValidatorChain() {
        LibroValidator tituloValidator = new TituloValidator();
        LibroValidator autorValidator = new AutorValidator();
        
        tituloValidator.setNext(autorValidator);
        
        return tituloValidator;
    }
}
