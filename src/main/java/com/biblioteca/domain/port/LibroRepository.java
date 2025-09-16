package com.biblioteca.domain.port;

import com.biblioteca.domain.model.Libro;
import java.util.List;
import java.util.Optional;

/**
 * Puerto para el repositorio de libros (interfaz del dominio)
 * Define los contratos que debe cumplir la implementación de infraestructura
 */
public interface LibroRepository {
    Libro save(Libro libro);
    Optional<Libro> findById(Long id);
    List<Libro> findAll();
    List<Libro> findByTitulo(String titulo);
    List<Libro> findByAutor(String autor);
    void deleteById(Long id);
    Long generateNextId();
}
