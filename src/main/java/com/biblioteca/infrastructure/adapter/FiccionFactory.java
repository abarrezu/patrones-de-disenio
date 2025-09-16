package com.biblioteca.infrastructure.adapter;

import com.biblioteca.domain.model.*;

/**
 * Factory concreto para crear libros de ficción
 */
public class FiccionFactory extends LibroFactory {
    
    @Override
    public Libro crearLibro(Long id, String titulo, String autor, FormatoLibro formato) {
        return LibroBuilder.builder()
                .setId(id)
                .setTitulo(titulo)
                .setAutor(autor)
                .setTipo(TipoLibro.FICCION)
                .setFormato(formato)
                .build();
    }
}
