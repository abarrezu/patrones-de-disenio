package com.biblioteca.domain.service;

import com.biblioteca.domain.model.Libro;
import java.util.List;

/**
 * Estrategia de búsqueda por autor
 */
public class SearchByAuthorStrategy implements SearchStrategy {
    
    @Override
    public List<Libro> search(String autor, List<Libro> libros) {
        return libros.stream()
                .filter(libro -> libro.getAutor().toLowerCase()
                        .contains(autor.toLowerCase()))
                .toList();
    }
}
