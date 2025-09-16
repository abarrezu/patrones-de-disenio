package com.biblioteca.domain.model;

import java.util.Objects;

/**
 * Entidad Libro del dominio
 * Implementa las reglas de negocio principales
 */
public class Libro {
    private final Long id;
    private final String titulo;
    private final String autor;
    private final TipoLibro tipo;
    private final FormatoLibro formato;
    private EstadoLibro estado;
    
    public Libro(Long id, String titulo, String autor, TipoLibro tipo, FormatoLibro formato) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.formato = formato;
        this.estado = EstadoLibro.DISPONIBLE;
    }
    
    public Libro(Long id, String titulo, String autor, TipoLibro tipo, FormatoLibro formato, EstadoLibro estado) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.formato = formato;
        this.estado = estado;
    }
    
    public boolean puedeSerPrestado() {
        return this.estado == EstadoLibro.DISPONIBLE;
    }
    
    public void prestar() {
        if (!puedeSerPrestado()) {
            throw new IllegalStateException("El libro no está disponible para préstamo");
        }
        this.estado = EstadoLibro.PRESTADO;
    }
    
    public void devolver() {
        if (this.estado != EstadoLibro.PRESTADO) {
            throw new IllegalStateException("El libro no está prestado");
        }
        this.estado = EstadoLibro.DISPONIBLE;
    }
    
    // Getters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public TipoLibro getTipo() { return tipo; }
    public FormatoLibro getFormato() { return formato; }
    public EstadoLibro getEstado() { return estado; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return Objects.equals(id, libro.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("Libro{id=%d, titulo='%s', autor='%s', tipo=%s, formato=%s, estado=%s}",
                id, titulo, autor, tipo.getDescripcion(), formato.getDescripcion(), estado.getDescripcion());
    }
}
