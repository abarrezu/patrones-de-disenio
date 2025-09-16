package com.biblioteca.infrastructure.adapter;

import com.biblioteca.domain.model.*;

/**
 * Patrón Adapter - Adapta la clase LegacyLibro para que implemente ILibro
 */
public class LegacyLibroAdapter implements ILibro {
    private final LegacyLibro legacyLibro;
    private final Long id;
    
    public LegacyLibroAdapter(LegacyLibro legacyLibro, Long id) {
        this.legacyLibro = legacyLibro;
        this.id = id;
    }
    
    @Override
    public Long getId() {
        return id;
    }
    
    @Override
    public String getTitulo() {
        return legacyLibro.getBookTitle();
    }
    
    @Override
    public String getAutor() {
        return legacyLibro.getBookAuthor();
    }
    
    @Override
    public TipoLibro getTipo() {
        // Adaptación de tipo legacy a enum moderno
        return "Fiction".equalsIgnoreCase(legacyLibro.getBookType()) 
               ? TipoLibro.FICCION 
               : TipoLibro.NO_FICCION;
    }
    
    @Override
    public FormatoLibro getFormato() {
        // Por defecto, libros legacy se consideran físicos
        return FormatoLibro.FISICO;
    }
    
    @Override
    public EstadoLibro getEstado() {
        return legacyLibro.isBookAvailable() 
               ? EstadoLibro.DISPONIBLE 
               : EstadoLibro.PRESTADO;
    }
    
    @Override
    public boolean puedeSerPrestado() {
        return legacyLibro.isBookAvailable();
    }
    
    @Override
    public void prestar() {
        throw new UnsupportedOperationException("Los libros legacy no soportan operaciones de modificación directa");
    }
    
    @Override
    public void devolver() {
        throw new UnsupportedOperationException("Los libros legacy no soportan operaciones de modificación directa");
    }
    
    @Override
    public String getDescripcion() {
        return String.format("Legacy Book: %s by %s (%s) - %s", 
                getTitulo(), getAutor(), getTipo().getDescripcion(), 
                getEstado().getDescripcion());
    }
}
