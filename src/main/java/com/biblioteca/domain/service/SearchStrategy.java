package com.biblioteca.domain.service;

import com.biblioteca.domain.model.Libro;
import java.util.List;

/**
 * Patrón Strategy - Interfaz para estrategias de búsqueda
 */
public interface SearchStrategy {
    List<Libro> search(String criterio, List<Libro> libros);
}
