package com.minitienda.dao;

import com.minitienda.exceptions.PersistenciaException;
import com.minitienda.modelo.Producto;

import java.util.List;

/**
 * Interface DAO para operaciones CRUD de Producto
 * Capa de Datos (DAO)
 */
public interface ProductoDAO {
    
    /**
     * Crea un nuevo producto en la base de datos
     * @param producto El producto a crear
     * @return El producto creado con su ID asignado
     * @throws PersistenciaException Si ocurre un error en la base de datos
     */
    Producto crear(Producto producto) throws PersistenciaException;
    
    /**
     * Busca un producto por su ID
     * @param id El ID del producto
     * @return El producto encontrado o null si no existe
     * @throws PersistenciaException Si ocurre un error en la base de datos
     */
    Producto buscarPorId(int id) throws PersistenciaException;
    
    /**
     * Obtiene todos los productos del inventario
     * @return Lista de todos los productos
     * @throws PersistenciaException Si ocurre un error en la base de datos
     */
    List<Producto> buscarTodos() throws PersistenciaException;
    
    /**
     * Busca productos por nombre (búsqueda parcial)
     * @param nombre El nombre o parte del nombre a buscar
     * @return Lista de productos que coinciden con la búsqueda
     * @throws PersistenciaException Si ocurre un error en la base de datos
     */
    List<Producto> buscarPorNombre(String nombre) throws PersistenciaException;
    
    /**
     * Actualiza un producto existente
     * @param producto El producto con los datos actualizados
     * @throws PersistenciaException Si ocurre un error en la base de datos
     */
    void actualizar(Producto producto) throws PersistenciaException;
    
    /**
     * Elimina un producto por su ID
     * @param id El ID del producto a eliminar
     * @throws PersistenciaException Si ocurre un error en la base de datos
     */
    void eliminar(int id) throws PersistenciaException;
    
    /**
     * Verifica si existe un producto con el nombre exacto
     * @param nombre El nombre a verificar
     * @return true si existe, false en caso contrario
     * @throws PersistenciaException Si ocurre un error en la base de datos
     */
    boolean existePorNombre(String nombre) throws PersistenciaException;
}
