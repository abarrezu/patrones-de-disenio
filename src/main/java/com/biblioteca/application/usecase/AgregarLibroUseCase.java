package com.biblioteca.application.usecase;

import com.biblioteca.domain.model.Libro;
import com.biblioteca.domain.model.LibroBuilder;
import com.biblioteca.domain.model.TipoLibro;
import com.biblioteca.domain.model.FormatoLibro;
import com.biblioteca.domain.port.LibroRepository;
import com.biblioteca.domain.service.LibroValidator;
import com.biblioteca.domain.service.ValidatorChainFactory;

/**
 * Caso de uso para agregar un libro
 */
public class AgregarLibroUseCase {
    private final LibroRepository libroRepository;
    private final LibroValidator validatorChain;
    
    public AgregarLibroUseCase(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
        this.validatorChain = ValidatorChainFactory.createValidatorChain();
    }
    
    public Libro ejecutar(String titulo, String autor, TipoLibro tipo, FormatoLibro formato) {
        Long nextId = libroRepository.generateNextId();
        
        Libro libro = LibroBuilder.builder()
                .setId(nextId)
                .setTitulo(titulo)
                .setAutor(autor)
                .setTipo(tipo)
                .setFormato(formato)
                .build();
        
        // Aplicar validaciones usando Chain of Responsibility
        validatorChain.validate(libro);
        
        return libroRepository.save(libro);
    }
}
