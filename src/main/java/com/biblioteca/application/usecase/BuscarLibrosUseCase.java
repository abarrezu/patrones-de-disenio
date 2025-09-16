package com.biblioteca.application.usecase;

import com.biblioteca.domain.model.Libro;
import com.biblioteca.domain.port.LibroRepository;
import com.biblioteca.domain.service.SearchStrategy;
import java.util.List;

/**
 * Caso de uso para buscar libros usando Strategy pattern
 */
public class BuscarLibrosUseCase {
    private final LibroRepository libroRepository;
    
    public BuscarLibrosUseCase(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }
    
    public List<Libro> ejecutar(String criterio, SearchStrategy strategy) {
        List<Libro> todosLosLibros = libroRepository.findAll();
        return strategy.search(criterio, todosLosLibros);
    }
    
    public List<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.findByTitulo(titulo);
    }
    
    public List<Libro> buscarPorAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }
}
