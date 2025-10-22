package com.minitienda.dao;

import com.minitienda.config.ConnectionFactory;
import com.minitienda.exceptions.PersistenciaException;
import com.minitienda.modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de ProductoDAO con JDBC
 * Capa de Datos (DAO) - Implementación
 */
public class ProductoDAOImpl implements ProductoDAO {

    @Override
    public Producto crear(Producto producto) throws PersistenciaException {
        String sql = "INSERT INTO productos(nombre, precio, stock) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, producto.getNombre());
            stmt.setDouble(2, producto.getPrecio());
            stmt.setInt(3, producto.getStock());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        producto.setId(generatedKeys.getInt(1));
                        return producto;
                    }
                }
            }
            
            throw new PersistenciaException("No se pudo crear el producto, no se generó el ID");

        } catch (SQLException e) {
            throw new PersistenciaException("Error al crear producto en la base de datos: " + e.getMessage(), e);
        }
    }

    @Override
    public Producto buscarPorId(int id) throws PersistenciaException {
        String sql = "SELECT id, nombre, precio, stock FROM productos WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearProducto(rs);
                }
            }
            
            return null;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar producto por ID: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Producto> buscarTodos() throws PersistenciaException {
        String sql = "SELECT id, nombre, precio, stock FROM productos ORDER BY nombre";
        List<Producto> productos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                productos.add(mapearProducto(rs));
            }

            return productos;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar productos: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) throws PersistenciaException {
        String sql = "SELECT id, nombre, precio, stock FROM productos WHERE nombre LIKE ? ORDER BY nombre";
        List<Producto> productos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nombre + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    productos.add(mapearProducto(rs));
                }
            }

            return productos;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar productos por nombre: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Producto producto) throws PersistenciaException {
        String sql = "UPDATE productos SET nombre = ?, precio = ?, stock = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, producto.getNombre());
            stmt.setDouble(2, producto.getPrecio());
            stmt.setInt(3, producto.getStock());
            stmt.setInt(4, producto.getId());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new PersistenciaException("No se encontró el producto con ID: " + producto.getId());
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar producto: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new PersistenciaException("No se encontró el producto con ID: " + id);
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar producto: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existePorNombre(String nombre) throws PersistenciaException {
        String sql = "SELECT COUNT(*) FROM productos WHERE LOWER(nombre) = LOWER(?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
            
            return false;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al verificar existencia de producto: " + e.getMessage(), e);
        }
    }

    /**
     * Método auxiliar para mapear un ResultSet a un objeto Producto
     */
    private Producto mapearProducto(ResultSet rs) throws SQLException {
        return new Producto(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getDouble("precio"),
                rs.getInt("stock")
        );
    }
}
