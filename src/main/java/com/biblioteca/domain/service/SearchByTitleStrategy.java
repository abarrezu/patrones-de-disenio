package com.biblioteca.domain.service;

import com.biblioteca.domain.model.Libro;
import java.util.List;

/**
 * Estrategia de búsqueda por título
 */
public class SearchByTitleStrategy implements SearchStrategy {
    
    @Override
    public List<Libro> search(String titulo, List<Libro> libros) {
        return libros.stream()
                .filter(libro -> libro.getTitulo().toLowerCase()
                        .contains(titulo.toLowerCase()))
                .toList();
    }
}
