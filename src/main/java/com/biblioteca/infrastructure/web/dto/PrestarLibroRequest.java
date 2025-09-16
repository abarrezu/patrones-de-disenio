package com.biblioteca.infrastructure.web.dto;

/**
 * DTO para prestar un libro
 */
public class PrestarLibroRequest {
    private String usuario;
    
    // Constructors
    public PrestarLibroRequest() {}
    
    public PrestarLibroRequest(String usuario) {
        this.usuario = usuario;
    }
    
    // Getters and Setters
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
}
