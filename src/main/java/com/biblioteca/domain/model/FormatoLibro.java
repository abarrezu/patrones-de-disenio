package com.biblioteca.domain.model;

public enum FormatoLibro {
    FISICO("Físico"),
    DIGITAL("Digital");
    
    private final String descripcion;
    
    FormatoLibro(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
}
