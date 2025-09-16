package com.biblioteca.domain.model;

public enum EstadoLibro {
    DISPONIBLE("Disponible"),
    PRESTADO("Prestado");
    
    private final String descripcion;
    
    EstadoLibro(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
}
