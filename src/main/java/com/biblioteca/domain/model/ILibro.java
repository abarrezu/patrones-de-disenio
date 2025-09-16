package com.biblioteca.domain.model;

/**
 * Interfaz base para decorador
 */
public interface ILibro {
    Long getId();
    String getTitulo();
    String getAutor();
    TipoLibro getTipo();
    FormatoLibro getFormato();
    EstadoLibro getEstado();
    boolean puedeSerPrestado();
    void prestar();
    void devolver();
    String getDescripcion();
}
