package com.biblioteca.infrastructure.web.dto;

/**
 * DTO para crear un nuevo libro
 */
public class CrearLibroRequest {
    
    private String titulo;
    private String autor;
    private String tipo; // "FICCION" o "NO_FICCION"
    private String formato; // "FISICO" o "DIGITAL"
    
    // Constructors
    public CrearLibroRequest() {}
    
    public CrearLibroRequest(String titulo, String autor, String tipo, String formato) {
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.formato = formato;
    }
    
    // Getters and Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
}
