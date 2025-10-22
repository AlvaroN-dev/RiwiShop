package com.minitienda.service;

import com.minitienda.dao.ProductoDAO;
import com.minitienda.dao.ProductoDAOImpl;
import com.minitienda.exceptions.DatoInvalidoException;
import com.minitienda.exceptions.DuplicadoException;
import com.minitienda.exceptions.PersistenciaException;
import com.minitienda.modelo.Producto;

import java.util.List;

/**
 * Implementación del servicio de inventario
 * Capa de Negocio (Service) - Contiene la lógica de negocio y validaciones
 */
public class InventarioServiceImpl implements InventarioServiceLocal {
    
    private final ProductoDAO productoDAO;

    public InventarioServiceImpl() {
        this.productoDAO = new ProductoDAOImpl();
    }
    
    // Constructor para inyección de dependencias (útil para testing)
    public InventarioServiceImpl(ProductoDAO productoDAO) {
        this.productoDAO = productoDAO;
    }

    @Override
    public Producto agregarProducto(String nombre, double precio, int stock) 
            throws DatoInvalidoException, DuplicadoException, PersistenciaException {
        
        // Validaciones de negocio
        validarNombre(nombre);
        validarPrecio(precio);
        validarStock(stock);
        
        // Verificar duplicados
        if (productoDAO.existePorNombre(nombre.trim())) {
            throw new DuplicadoException("Ya existe un producto con el nombre: " + nombre.trim());
        }
        
        // Crear el producto
        Producto producto = new Producto(nombre.trim(), precio, stock);
        return productoDAO.crear(producto);
    }

    @Override
    public void actualizarPrecio(int id, double nuevoPrecio) 
            throws DatoInvalidoException, PersistenciaException {
        
        // Validar el nuevo precio
        validarPrecio(nuevoPrecio);
        
        // Buscar el producto
        Producto producto = productoDAO.buscarPorId(id);
        if (producto == null) {
            throw new DatoInvalidoException("No existe un producto con ID: " + id);
        }
        
        // Actualizar el precio
        producto.setPrecio(nuevoPrecio);
        productoDAO.actualizar(producto);
    }

    @Override
    public void actualizarStock(int id, int nuevoStock) 
            throws DatoInvalidoException, PersistenciaException {
        
        // Validar el nuevo stock
        validarStock(nuevoStock);
        
        // Buscar el producto
        Producto producto = productoDAO.buscarPorId(id);
        if (producto == null) {
            throw new DatoInvalidoException("No existe un producto con ID: " + id);
        }
        
        // Actualizar el stock
        producto.setStock(nuevoStock);
        productoDAO.actualizar(producto);
    }

    @Override
    public void eliminarProducto(int id) throws PersistenciaException {
        // Delegar directamente al DAO
        productoDAO.eliminar(id);
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) 
            throws DatoInvalidoException, PersistenciaException {
        
        // Validar el nombre
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoInvalidoException("Debe ingresar un nombre para buscar");
        }
        
        return productoDAO.buscarPorNombre(nombre.trim());
    }

    @Override
    public List<Producto> listarTodos() throws PersistenciaException {
        return productoDAO.buscarTodos();
    }

    @Override
    public Producto buscarPorId(int id) throws PersistenciaException {
        return productoDAO.buscarPorId(id);
    }

    // ==================== Métodos de validación ====================
    
    private void validarNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoInvalidoException("El nombre del producto no puede estar vacío");
        }
        
        if (nombre.trim().length() < 3) {
            throw new DatoInvalidoException("El nombre del producto debe tener al menos 3 caracteres");
        }
        
        if (nombre.trim().length() > 100) {
            throw new DatoInvalidoException("El nombre del producto no puede exceder 100 caracteres");
        }
    }
    
    private void validarPrecio(double precio) throws DatoInvalidoException {
        if (precio < 0) {
            throw new DatoInvalidoException("El precio no puede ser negativo");
        }
        
        if (precio == 0) {
            throw new DatoInvalidoException("El precio debe ser mayor a cero");
        }
        
        if (precio > 999999.99) {
            throw new DatoInvalidoException("El precio no puede exceder $999,999.99");
        }
    }
    
    private void validarStock(int stock) throws DatoInvalidoException {
        if (stock < 0) {
            throw new DatoInvalidoException("El stock no puede ser negativo");
        }
        
        if (stock > 99999) {
            throw new DatoInvalidoException("El stock no puede exceder 99,999 unidades");
        }
    }
}
