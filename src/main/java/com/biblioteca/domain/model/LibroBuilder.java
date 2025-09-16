package com.biblioteca.domain.model;

/**
 * Patrón Builder para construir objetos Libro de manera flexible
 */
public class LibroBuilder {
    private Long id;
    private String titulo;
    private String autor;
    private TipoLibro tipo;
    private FormatoLibro formato;
    private EstadoLibro estado = EstadoLibro.DISPONIBLE;
    
    public LibroBuilder setId(Long id) {
        this.id = id;
        return this;
    }
    
    public LibroBuilder setTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }
    
    public LibroBuilder setAutor(String autor) {
        this.autor = autor;
        return this;
    }
    
    public LibroBuilder setTipo(TipoLibro tipo) {
        this.tipo = tipo;
        return this;
    }
    
    public LibroBuilder setFormato(FormatoLibro formato) {
        this.formato = formato;
        return this;
    }
    
    public LibroBuilder setEstado(EstadoLibro estado) {
        this.estado = estado;
        return this;
    }
    
    public Libro build() {
        validateRequiredFields();
        return new Libro(id, titulo, autor, tipo, formato, estado);
    }
    
    private void validateRequiredFields() {
        if (id == null) {
            throw new IllegalArgumentException("ID es requerido");
        }
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título es requerido");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("Autor es requerido");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo es requerido");
        }
        if (formato == null) {
            throw new IllegalArgumentException("Formato es requerido");
        }
    }
    
    public static LibroBuilder builder() {
        return new LibroBuilder();
    }
}
