package com.minitienda.service;

import com.minitienda.exceptions.DatoInvalidoException;
import com.minitienda.exceptions.DuplicadoException;
import com.minitienda.exceptions.PersistenciaException;
import com.minitienda.modelo.Producto;

import java.util.List;

/**
 * Interface del servicio de inventario
 * Capa de Negocio (Service) - Define el contrato de la lógica de negocio
 */
public interface InventarioServiceLocal {
    
    /**
     * Agrega un nuevo producto al inventario
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param stock Cantidad en stock
     * @return El producto creado
     * @throws DatoInvalidoException Si los datos son inválidos
     * @throws DuplicadoException Si ya existe un producto con ese nombre
     * @throws PersistenciaException Si hay un error en la base de datos
     */
    Producto agregarProducto(String nombre, double precio, int stock) 
            throws DatoInvalidoException, DuplicadoException, PersistenciaException;
    
    /**
     * Actualiza el precio de un producto
     * @param id ID del producto
     * @param nuevoPrecio Nuevo precio
     * @throws DatoInvalidoException Si el precio es inválido
     * @throws PersistenciaException Si hay un error en la base de datos
     */
    void actualizarPrecio(int id, double nuevoPrecio) 
            throws DatoInvalidoException, PersistenciaException;
    
    /**
     * Actualiza el stock de un producto
     * @param id ID del producto
     * @param nuevoStock Nuevo stock
     * @throws DatoInvalidoException Si el stock es inválido
     * @throws PersistenciaException Si hay un error en la base de datos
     */
    void actualizarStock(int id, int nuevoStock) 
            throws DatoInvalidoException, PersistenciaException;
    
    /**
     * Elimina un producto del inventario
     * @param id ID del producto a eliminar
     * @throws PersistenciaException Si hay un error en la base de datos
     */
    void eliminarProducto(int id) throws PersistenciaException;
    
    /**
     * Busca productos por nombre
     * @param nombre Nombre o parte del nombre a buscar
     * @return Lista de productos encontrados
     * @throws DatoInvalidoException Si el nombre es inválido
     * @throws PersistenciaException Si hay un error en la base de datos
     */
    List<Producto> buscarPorNombre(String nombre) 
            throws DatoInvalidoException, PersistenciaException;
    
    /**
     * Lista todos los productos del inventario
     * @return Lista de todos los productos
     * @throws PersistenciaException Si hay un error en la base de datos
     */
    List<Producto> listarTodos() throws PersistenciaException;
    
    /**
     * Busca un producto por su ID
     * @param id ID del producto
     * @return El producto encontrado o null si no existe
     * @throws PersistenciaException Si hay un error en la base de datos
     */
    Producto buscarPorId(int id) throws PersistenciaException;
}
