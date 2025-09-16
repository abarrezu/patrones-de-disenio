package com.biblioteca;

import com.biblioteca.application.usecase.*;
import com.biblioteca.domain.model.*;
import com.biblioteca.domain.port.LibroRepository;
import com.biblioteca.domain.port.NotificationService;
import com.biblioteca.domain.service.SearchByTitleStrategy;
import com.biblioteca.domain.service.SearchByAuthorStrategy;
import com.biblioteca.infrastructure.adapter.*;
import com.biblioteca.infrastructure.persistence.DatabaseConnection;
import com.biblioteca.infrastructure.persistence.H2LibroRepository;

import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Clase principal que demuestra el uso de todos los patrones de diseño
 * en una arquitectura hexagonal
 */
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    
    public static void main(String[] args) {
        LOGGER.info("=== INICIANDO SISTEMA DE BIBLIOTECA HEXAGONAL ===");
        
        try {
            // Configuración de dependencias (inyección manual - en un proyecto real usaríamos Spring/CDI)
            LibroRepository libroRepository = new H2LibroRepository();
            NotificationService notificationService = new NotificationServiceImpl();
            
            // Configurar observadores
            PrestamoObserver prestamoObserver = new PrestamoObserver();
            notificationService.addObserver(prestamoObserver);
            
            // Crear casos de uso
            AgregarLibroUseCase agregarLibroUseCase = new AgregarLibroUseCase(libroRepository);
            BuscarLibrosUseCase buscarLibrosUseCase = new BuscarLibrosUseCase(libroRepository);
            ListarLibrosUseCase listarLibrosUseCase = new ListarLibrosUseCase(libroRepository);
            PrestarLibroUseCase prestarLibroUseCase = new PrestarLibroUseCase(libroRepository, notificationService);
            DevolverLibroUseCase devolverLibroUseCase = new DevolverLibroUseCase(libroRepository, notificationService);
            
            demostrarPatrones(agregarLibroUseCase, buscarLibrosUseCase, listarLibrosUseCase, 
                             prestarLibroUseCase, devolverLibroUseCase, libroRepository);
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en la aplicación", e);
        } finally {
            // Cerrar conexión a la base de datos
            DatabaseConnection.getInstance().closeConnection();
            LOGGER.info("=== SISTEMA FINALIZADO ===");
        }
    }
    
    private static void demostrarPatrones(AgregarLibroUseCase agregarLibroUseCase,
                                        BuscarLibrosUseCase buscarLibrosUseCase,
                                        ListarLibrosUseCase listarLibrosUseCase,
                                        PrestarLibroUseCase prestarLibroUseCase,
                                        DevolverLibroUseCase devolverLibroUseCase,
                                        LibroRepository libroRepository) {
        
        LOGGER.info("\n--- DEMOSTRANDO PATRÓN BUILDER Y CHAIN OF RESPONSIBILITY ---");
        demostrarBuilderYValidaciones(agregarLibroUseCase);
        
        LOGGER.info("\n--- DEMOSTRANDO PATRÓN FACTORY METHOD ---");
        demostrarFactoryMethod(libroRepository);
        
        LOGGER.info("\n--- DEMOSTRANDO PATRÓN ABSTRACT FACTORY ---");
        demostrarAbstractFactory(libroRepository);
        
        LOGGER.info("\n--- DEMOSTRANDO PATRÓN STRATEGY ---");
        demostrarStrategy(buscarLibrosUseCase);
        
        LOGGER.info("\n--- DEMOSTRANDO PATRÓN DECORATOR Y OBSERVER ---");
        demostrarDecoratorYObserver(prestarLibroUseCase, devolverLibroUseCase);
        
        LOGGER.info("\n--- DEMOSTRANDO PATRÓN ADAPTER ---");
        demostrarAdapter();
        
        LOGGER.info("\n--- LISTANDO TODOS LOS LIBROS ---");
        List<Libro> todosLosLibros = listarLibrosUseCase.ejecutar();
        todosLosLibros.forEach(libro -> LOGGER.info(libro.toString()));
    }
    
    private static void demostrarBuilderYValidaciones(AgregarLibroUseCase agregarLibroUseCase) {
        try {
            // Usando Builder para crear libros con validaciones (Chain of Responsibility)
            Libro libro1 = agregarLibroUseCase.ejecutar("El Quijote", "Miguel de Cervantes", 
                                                       TipoLibro.FICCION, FormatoLibro.FISICO);
            LOGGER.info("Libro agregado: " + libro1);
            
            Libro libro2 = agregarLibroUseCase.ejecutar("Sapiens", "Yuval Noah Harari", 
                                                       TipoLibro.NO_FICCION, FormatoLibro.DIGITAL);
            LOGGER.info("Libro agregado: " + libro2);
            
            // Intentar crear libro con datos inválidos
            try {
                agregarLibroUseCase.ejecutar("", "Autor Válido", TipoLibro.FICCION, FormatoLibro.FISICO);
            } catch (Exception e) {
                LOGGER.warning("Validación exitosa - Error esperado: " + e.getMessage());
            }
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en demostración Builder", e);
        }
    }
    
    private static void demostrarFactoryMethod(LibroRepository libroRepository) {
        try {
            // Usando Factory Method
            FiccionFactory ficcionFactory = new FiccionFactory();
            NoFiccionFactory noFiccionFactory = new NoFiccionFactory();
            
            Long nextId = libroRepository.generateNextId();
            Libro libroFiccion = ficcionFactory.crearLibro(nextId, "1984", "George Orwell", FormatoLibro.FISICO);
            libroRepository.save(libroFiccion);
            LOGGER.info("Libro de ficción creado con Factory: " + libroFiccion);
            
            nextId = libroRepository.generateNextId();
            Libro libroNoFiccion = noFiccionFactory.crearLibro(nextId, "Clean Code", "Robert Martin", FormatoLibro.DIGITAL);
            libroRepository.save(libroNoFiccion);
            LOGGER.info("Libro de no ficción creado con Factory: " + libroNoFiccion);
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en demostración Factory Method", e);
        }
    }
    
    private static void demostrarAbstractFactory(LibroRepository libroRepository) {
        try {
            // Usando Abstract Factory
            AbstractLibroFactory fisicoFactory = AbstractLibroFactory.getFactory(FormatoLibro.FISICO);
            AbstractLibroFactory digitalFactory = AbstractLibroFactory.getFactory(FormatoLibro.DIGITAL);
            
            Long nextId = libroRepository.generateNextId();
            Libro libroFisicoFiccion = fisicoFactory.crearLibroFiccion(nextId, "Cien años de soledad", "Gabriel García Márquez");
            libroRepository.save(libroFisicoFiccion);
            LOGGER.info("Libro físico de ficción: " + libroFisicoFiccion);
            
            nextId = libroRepository.generateNextId();
            Libro libroDigitalNoFiccion = digitalFactory.crearLibroNoFiccion(nextId, "The Pragmatic Programmer", "Andy Hunt");
            libroRepository.save(libroDigitalNoFiccion);
            LOGGER.info("Libro digital de no ficción: " + libroDigitalNoFiccion);
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en demostración Abstract Factory", e);
        }
    }
    
    private static void demostrarStrategy(BuscarLibrosUseCase buscarLibrosUseCase) {
        try {
            // Usando Strategy para búsquedas
            SearchByTitleStrategy titleStrategy = new SearchByTitleStrategy();
            SearchByAuthorStrategy authorStrategy = new SearchByAuthorStrategy();
            
            List<Libro> librosPorTitulo = buscarLibrosUseCase.ejecutar("Clean", titleStrategy);
            LOGGER.info("Búsqueda por título 'Clean': " + librosPorTitulo.size() + " resultados");
            
            List<Libro> librosPorAutor = buscarLibrosUseCase.ejecutar("Cervantes", authorStrategy);
            LOGGER.info("Búsqueda por autor 'Cervantes': " + librosPorAutor.size() + " resultados");
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en demostración Strategy", e);
        }
    }
    
    private static void demostrarDecoratorYObserver(PrestarLibroUseCase prestarLibroUseCase,
                                                   DevolverLibroUseCase devolverLibroUseCase) {
        try {
            // Usando Decorator y Observer
            Long libroId = 1L; // ID del primer libro agregado
            
            // Prestar libro (activará Observer)
            PrestamoDecorator prestamoDecorator = prestarLibroUseCase.ejecutar(libroId, "Juan Pérez");
            LOGGER.info("Libro prestado con Decorator: " + prestamoDecorator.getDescripcion());
            
            // Devolver libro (activará Observer)
            Libro libroDevuelto = devolverLibroUseCase.ejecutar(libroId);
            LOGGER.info("Libro devuelto: " + libroDevuelto);
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en demostración Decorator/Observer", e);
        }
    }
    
    private static void demostrarAdapter() {
        try {
            // Usando Adapter para integrar sistema legacy
            LegacyLibro legacyBook = new LegacyLibro("Old Book Title", "Old Author", "Fiction", true);
            LegacyLibroAdapter adapter = new LegacyLibroAdapter(legacyBook, 999L);
            
            LOGGER.info("Libro legacy adaptado: " + adapter.getDescripcion());
            LOGGER.info("Título adaptado: " + adapter.getTitulo());
            LOGGER.info("Tipo adaptado: " + adapter.getTipo());
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en demostración Adapter", e);
        }
    }
}
