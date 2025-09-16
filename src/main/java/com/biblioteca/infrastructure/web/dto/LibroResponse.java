package com.biblioteca.infrastructure.web.dto;

/**
 * DTO para respuesta de libro
 */
public class LibroResponse {
    private Long id;
    private String titulo;
    private String autor;
    private String tipo;
    private String formato;
    private String estado;
    
    // Constructor vacío
    public LibroResponse() {}
    
    // Constructor completo
    public LibroResponse(Long id, String titulo, String autor, String tipo, String formato, String estado) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.formato = formato;
        this.estado = estado;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
