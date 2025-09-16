package com.biblioteca.domain.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Patrón Decorator - Añade funcionalidad de préstamo con información adicional
 */
public class PrestamoDecorator implements ILibro {
    private final ILibro libro;
    private LocalDateTime fechaPrestamo;
    private String usuarioPrestamo;
    
    public PrestamoDecorator(ILibro libro) {
        this.libro = libro;
    }
    
    public void prestarA(String usuario) {
        if (!libro.puedeSerPrestado()) {
            throw new IllegalStateException("El libro no está disponible para préstamo");
        }
        
        this.usuarioPrestamo = usuario;
        this.fechaPrestamo = LocalDateTime.now();
        libro.prestar();
    }
    
    @Override
    public void prestar() {
        prestarA("Usuario desconocido");
    }
    
    @Override
    public void devolver() {
        libro.devolver();
        this.usuarioPrestamo = null;
        this.fechaPrestamo = null;
    }
    
    @Override
    public String getDescripcion() {
        String descripcionBase = libro.getDescripcion();
        if (fechaPrestamo != null && usuarioPrestamo != null) {
            String fecha = fechaPrestamo.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            return descripcionBase + String.format(" [Prestado a: %s desde: %s]", usuarioPrestamo, fecha);
        }
        return descripcionBase;
    }
    
    // Delegación de métodos
    @Override
    public Long getId() { return libro.getId(); }
    
    @Override
    public String getTitulo() { return libro.getTitulo(); }
    
    @Override
    public String getAutor() { return libro.getAutor(); }
    
    @Override
    public TipoLibro getTipo() { return libro.getTipo(); }
    
    @Override
    public FormatoLibro getFormato() { return libro.getFormato(); }
    
    @Override
    public EstadoLibro getEstado() { return libro.getEstado(); }
    
    @Override
    public boolean puedeSerPrestado() { return libro.puedeSerPrestado(); }
    
    // Getters adicionales
    public LocalDateTime getFechaPrestamo() { return fechaPrestamo; }
    public String getUsuarioPrestamo() { return usuarioPrestamo; }
}
