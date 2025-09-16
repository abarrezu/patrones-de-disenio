package com.biblioteca.infrastructure.configuration;

import com.biblioteca.application.usecase.*;
import com.biblioteca.domain.port.LibroRepository;
import com.biblioteca.domain.port.NotificationService;
import com.biblioteca.infrastructure.adapter.NotificationServiceImpl;
import com.biblioteca.infrastructure.adapter.PrestamoObserver;
import com.biblioteca.infrastructure.persistence.H2LibroRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de inyección de dependencias para Spring Boot
 * Implementa el patrón de arquitectura hexagonal
 */
@Configuration
public class BibliotecaConfiguration {
    
    // ========= CAPA DE INFRAESTRUCTURA =========
    
    @Bean
    public LibroRepository libroRepository() {
        return new H2LibroRepository();
    }
    
    @Bean
    public NotificationService notificationService() {
        NotificationServiceImpl service = new NotificationServiceImpl();
        // Configurar observadores
        service.addObserver(new PrestamoObserver());
        return service;
    }
    
    // ========= CAPA DE APLICACIÓN =========
    
    @Bean
    public AgregarLibroUseCase agregarLibroUseCase(LibroRepository libroRepository) {
        return new AgregarLibroUseCase(libroRepository);
    }
    
    @Bean
    public BuscarLibrosUseCase buscarLibrosUseCase(LibroRepository libroRepository) {
        return new BuscarLibrosUseCase(libroRepository);
    }
    
    @Bean
    public ListarLibrosUseCase listarLibrosUseCase(LibroRepository libroRepository) {
        return new ListarLibrosUseCase(libroRepository);
    }
    
    @Bean
    public PrestarLibroUseCase prestarLibroUseCase(LibroRepository libroRepository, 
                                                  NotificationService notificationService) {
        return new PrestarLibroUseCase(libroRepository, notificationService);
    }
    
    @Bean
    public DevolverLibroUseCase devolverLibroUseCase(LibroRepository libroRepository, 
                                                    NotificationService notificationService) {
        return new DevolverLibroUseCase(libroRepository, notificationService);
    }
}
