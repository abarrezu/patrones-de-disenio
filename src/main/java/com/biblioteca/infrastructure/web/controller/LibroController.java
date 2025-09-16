package com.biblioteca.infrastructure.web.controller;

import com.biblioteca.application.usecase.*;
import com.biblioteca.domain.model.Libro;
import com.biblioteca.domain.model.PrestamoDecorator;
import com.biblioteca.domain.service.SearchByAuthorStrategy;
import com.biblioteca.domain.service.SearchByTitleStrategy;
import com.biblioteca.infrastructure.web.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de libros
 */
@RestController
@RequestMapping("/api/libros")
@CrossOrigin(origins = "*")
public class LibroController {
    
    private final AgregarLibroUseCase agregarLibroUseCase;
    private final BuscarLibrosUseCase buscarLibrosUseCase;
    private final ListarLibrosUseCase listarLibrosUseCase;
    private final PrestarLibroUseCase prestarLibroUseCase;
    private final DevolverLibroUseCase devolverLibroUseCase;
    
    @Autowired
    public LibroController(AgregarLibroUseCase agregarLibroUseCase,
                          BuscarLibrosUseCase buscarLibrosUseCase,
                          ListarLibrosUseCase listarLibrosUseCase,
                          PrestarLibroUseCase prestarLibroUseCase,
                          DevolverLibroUseCase devolverLibroUseCase) {
        this.agregarLibroUseCase = agregarLibroUseCase;
        this.buscarLibrosUseCase = buscarLibrosUseCase;
        this.listarLibrosUseCase = listarLibrosUseCase;
        this.prestarLibroUseCase = prestarLibroUseCase;
        this.devolverLibroUseCase = devolverLibroUseCase;
    }
    
    /**
     * Crear un nuevo libro
     */
    @PostMapping
    public ResponseEntity<LibroResponse> crearLibro(@RequestBody CrearLibroRequest request) {
        try {
            Libro libro = agregarLibroUseCase.ejecutar(
                    request.getTitulo(),
                    request.getAutor(),
                    LibroMapper.toTipoLibro(request.getTipo()),
                    LibroMapper.toFormatoLibro(request.getFormato())
            );
            
            LibroResponse response = LibroMapper.toResponse(libro);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Listar todos los libros
     */
    @GetMapping
    public ResponseEntity<List<LibroResponse>> listarLibros() {
        try {
            List<Libro> libros = listarLibrosUseCase.ejecutar();
            List<LibroResponse> response = libros.stream()
                    .map(LibroMapper::toResponse)
                    .toList();
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Buscar libros por título
     */
    @GetMapping("/buscar/titulo")
    public ResponseEntity<List<LibroResponse>> buscarPorTitulo(@RequestParam String titulo) {
        try {
            List<Libro> libros = buscarLibrosUseCase.ejecutar(titulo, new SearchByTitleStrategy());
            List<LibroResponse> response = libros.stream()
                    .map(LibroMapper::toResponse)
                    .toList();
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Buscar libros por autor
     */
    @GetMapping("/buscar/autor")
    public ResponseEntity<List<LibroResponse>> buscarPorAutor(@RequestParam String autor) {
        try {
            List<Libro> libros = buscarLibrosUseCase.ejecutar(autor, new SearchByAuthorStrategy());
            List<LibroResponse> response = libros.stream()
                    .map(LibroMapper::toResponse)
                    .toList();
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Prestar un libro
     */
    @PostMapping("/{id}/prestar")
    public ResponseEntity<PrestamoResponse> prestarLibro(@PathVariable Long id, 
                                                        @RequestBody PrestarLibroRequest request) {
        try {
            PrestamoDecorator prestamo = prestarLibroUseCase.ejecutar(id, request.getUsuario());
            PrestamoResponse response = LibroMapper.toPrestamoResponse(prestamo);
            
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Devolver un libro
     */
    @PostMapping("/{id}/devolver")
    public ResponseEntity<LibroResponse> devolverLibro(@PathVariable Long id) {
        try {
            Libro libro = devolverLibroUseCase.ejecutar(id);
            LibroResponse response = LibroMapper.toResponse(libro);
            
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
