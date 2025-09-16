package com.biblioteca.infrastructure.persistence;

import com.biblioteca.domain.model.*;
import com.biblioteca.domain.port.LibroRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Implementación concreta del repositorio de libros para H2
 */
public class H2LibroRepository implements LibroRepository {
    private final DatabaseConnection databaseConnection;
    private final AtomicLong idCounter = new AtomicLong(1);
    
    public H2LibroRepository() {
        this.databaseConnection = DatabaseConnection.getInstance();
    }
    
    @Override
    public Libro save(Libro libro) {
        if (existsById(libro.getId())) {
            return update(libro);
        } else {
            return insert(libro);
        }
    }
    
    private boolean existsById(Long id) {
        String sql = "SELECT COUNT(*) FROM libros WHERE id = ?";
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error al verificar existencia del libro", e);
        }
    }
    
    private Libro insert(Libro libro) {
        String sql = "INSERT INTO libros (id, titulo, autor, tipo, formato, estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            setStatementParameters(stmt, libro);
            stmt.executeUpdate();
            return libro;
        } catch (SQLException e) {
            throw new DatabaseException("Error al insertar libro", e);
        }
    }
    
    private Libro update(Libro libro) {
        String sql = "UPDATE libros SET titulo = ?, autor = ?, tipo = ?, formato = ?, estado = ? WHERE id = ?";
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, libro.getTitulo());
            stmt.setString(2, libro.getAutor());
            stmt.setString(3, libro.getTipo().name());
            stmt.setString(4, libro.getFormato().name());
            stmt.setString(5, libro.getEstado().name());
            stmt.setLong(6, libro.getId());
            
            stmt.executeUpdate();
            return libro;
        } catch (SQLException e) {
            throw new DatabaseException("Error al actualizar libro", e);
        }
    }
    
    private void setStatementParameters(PreparedStatement stmt, Libro libro) throws SQLException {
        stmt.setLong(1, libro.getId());
        stmt.setString(2, libro.getTitulo());
        stmt.setString(3, libro.getAutor());
        stmt.setString(4, libro.getTipo().name());
        stmt.setString(5, libro.getFormato().name());
        stmt.setString(6, libro.getEstado().name());
    }
    
    @Override
    public Optional<Libro> findById(Long id) {
        String sql = "SELECT id, titulo, autor, tipo, formato, estado FROM libros WHERE id = ?";
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToLibro(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error al buscar libro por ID", e);
        }
    }
    
    @Override
    public List<Libro> findAll() {
        String sql = "SELECT id, titulo, autor, tipo, formato, estado FROM libros ORDER BY id";
        List<Libro> libros = new ArrayList<>();
        
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                libros.add(mapResultSetToLibro(rs));
            }
            return libros;
        } catch (SQLException e) {
            throw new DatabaseException("Error al obtener todos los libros", e);
        }
    }
    
    @Override
    public List<Libro> findByTitulo(String titulo) {
        String sql = "SELECT id, titulo, autor, tipo, formato, estado FROM libros WHERE LOWER(titulo) LIKE LOWER(?) ORDER BY titulo";
        List<Libro> libros = new ArrayList<>();
        
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + titulo + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    libros.add(mapResultSetToLibro(rs));
                }
                return libros;
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error al buscar libros por título", e);
        }
    }
    
    @Override
    public List<Libro> findByAutor(String autor) {
        String sql = "SELECT id, titulo, autor, tipo, formato, estado FROM libros WHERE LOWER(autor) LIKE LOWER(?) ORDER BY autor";
        List<Libro> libros = new ArrayList<>();
        
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + autor + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    libros.add(mapResultSetToLibro(rs));
                }
                return libros;
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error al buscar libros por autor", e);
        }
    }
    
    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM libros WHERE id = ?";
        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error al eliminar libro", e);
        }
    }
    
    @Override
    public Long generateNextId() {
        return idCounter.getAndIncrement();
    }
    
    private Libro mapResultSetToLibro(ResultSet rs) throws SQLException {
        return new Libro(
                rs.getLong("id"),
                rs.getString("titulo"),
                rs.getString("autor"),
                TipoLibro.valueOf(rs.getString("tipo")),
                FormatoLibro.valueOf(rs.getString("formato")),
                EstadoLibro.valueOf(rs.getString("estado"))
        );
    }
}
