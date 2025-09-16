package com.biblioteca.infrastructure.adapter;

import com.biblioteca.domain.model.*;

/**
 * Factory concreto para crear libros de no ficción
 */
public class NoFiccionFactory extends LibroFactory {
    
    @Override
    public Libro crearLibro(Long id, String titulo, String autor, FormatoLibro formato) {
        return LibroBuilder.builder()
                .setId(id)
                .setTitulo(titulo)
                .setAutor(autor)
                .setTipo(TipoLibro.NO_FICCION)
                .setFormato(formato)
                .build();
    }
}
