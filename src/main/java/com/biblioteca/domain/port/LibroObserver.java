package com.biblioteca.domain.port;

import com.biblioteca.domain.model.Libro;

/**
 * Interfaz para el patrón Observer
 */
public interface LibroObserver {
    void onLibroPrestado(Libro libro);
    void onLibroDevuelto(Libro libro);
}
