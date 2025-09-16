package com.biblioteca.infrastructure.web.dto;

import com.biblioteca.domain.model.*;

/**
 * Mapper para convertir entre entidades del dominio y DTOs
 */
public class LibroMapper {
    
    public static LibroResponse toResponse(Libro libro) {
        return new LibroResponse(
                libro.getId(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getTipo().name(),
                libro.getFormato().name(),
                libro.getEstado().name()
        );
    }
    
    public static TipoLibro toTipoLibro(String tipo) {
        return switch (tipo.toUpperCase()) {
            case "FICCION" -> TipoLibro.FICCION;
            case "NO_FICCION" -> TipoLibro.NO_FICCION;
            default -> throw new IllegalArgumentException("Tipo de libro inválido: " + tipo);
        };
    }
    
    public static FormatoLibro toFormatoLibro(String formato) {
        return switch (formato.toUpperCase()) {
            case "FISICO" -> FormatoLibro.FISICO;
            case "DIGITAL" -> FormatoLibro.DIGITAL;
            default -> throw new IllegalArgumentException("Formato de libro inválido: " + formato);
        };
    }
    
    public static PrestamoResponse toPrestamoResponse(PrestamoDecorator prestamo) {
        return new PrestamoResponse(
                prestamo.getId(),
                prestamo.getTitulo(),
                prestamo.getAutor(),
                prestamo.getUsuarioPrestamo(),
                prestamo.getFechaPrestamo(),
                prestamo.getDescripcion()
        );
    }
}
