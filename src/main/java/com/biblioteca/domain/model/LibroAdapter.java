package com.biblioteca.domain.model;

/**
 * Adaptador para que Libro implemente ILibro
 */
public class LibroAdapter implements ILibro {
    private final Libro libro;
    
    public LibroAdapter(Libro libro) {
        this.libro = libro;
    }
    
    @Override
    public Long getId() {
        return libro.getId();
    }
    
    @Override
    public String getTitulo() {
        return libro.getTitulo();
    }
    
    @Override
    public String getAutor() {
        return libro.getAutor();
    }
    
    @Override
    public TipoLibro getTipo() {
        return libro.getTipo();
    }
    
    @Override
    public FormatoLibro getFormato() {
        return libro.getFormato();
    }
    
    @Override
    public EstadoLibro getEstado() {
        return libro.getEstado();
    }
    
    @Override
    public boolean puedeSerPrestado() {
        return libro.puedeSerPrestado();
    }
    
    @Override
    public void prestar() {
        libro.prestar();
    }
    
    @Override
    public void devolver() {
        libro.devolver();
    }
    
    @Override
    public String getDescripcion() {
        return libro.toString();
    }
    
    public Libro getLibro() {
        return libro;
    }
}
