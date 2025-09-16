package com.biblioteca.application.usecase;

import com.biblioteca.domain.model.Libro;
import com.biblioteca.domain.port.LibroRepository;
import java.util.List;

/**
 * Caso de uso para listar todos los libros
 */
public class ListarLibrosUseCase {
    private final LibroRepository libroRepository;
    
    public ListarLibrosUseCase(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }
    
    public List<Libro> ejecutar() {
        return libroRepository.findAll();
    }
}
