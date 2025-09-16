package com.biblioteca.infrastructure.web.dto;

import java.time.LocalDateTime;

/**
 * DTO para respuesta de préstamo
 */
public class PrestamoResponse {
    private Long libroId;
    private String titulo;
    private String autor;
    private String usuario;
    private LocalDateTime fechaPrestamo;
    private String descripcion;
    
    // Constructor vacío
    public PrestamoResponse() {}
    
    // Constructor completo
    public PrestamoResponse(Long libroId, String titulo, String autor, String usuario, 
                          LocalDateTime fechaPrestamo, String descripcion) {
        this.libroId = libroId;
        this.titulo = titulo;
        this.autor = autor;
        this.usuario = usuario;
        this.fechaPrestamo = fechaPrestamo;
        this.descripcion = descripcion;
    }
    
    // Getters and Setters
    public Long getLibroId() { return libroId; }
    public void setLibroId(Long libroId) { this.libroId = libroId; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    
    public LocalDateTime getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDateTime fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
