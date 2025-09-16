package com.biblioteca.infrastructure.adapter;

import com.biblioteca.domain.model.*;

/**
 * Factory para crear libros físicos
 */
public class LibroFisicoFactory extends AbstractLibroFactory {
    
    @Override
    public Libro crearLibroFiccion(Long id, String titulo, String autor) {
        return LibroBuilder.builder()
                .setId(id)
                .setTitulo(titulo)
                .setAutor(autor)
                .setTipo(TipoLibro.FICCION)
                .setFormato(FormatoLibro.FISICO)
                .build();
    }
    
    @Override
    public Libro crearLibroNoFiccion(Long id, String titulo, String autor) {
        return LibroBuilder.builder()
                .setId(id)
                .setTitulo(titulo)
                .setAutor(autor)
                .setTipo(TipoLibro.NO_FICCION)
                .setFormato(FormatoLibro.FISICO)
                .build();
    }
}
