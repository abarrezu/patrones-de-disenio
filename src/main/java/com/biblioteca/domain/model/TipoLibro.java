package com.biblioteca.domain.model;

public enum TipoLibro {
    FICCION("Ficción"),
    NO_FICCION("No Ficción");
    
    private final String descripcion;
    
    TipoLibro(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
}
