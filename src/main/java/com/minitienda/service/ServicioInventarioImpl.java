package com.minitienda.service;

import com.minitienda.interfaces.ServicioInventario;
import com.minitienda.modelo.Producto;
import com.minitienda.repositorio.ProductoRepositorio;

import java.util.List;

public class ServicioInventarioImpl implements ServicioInventario {
    private final ProductoRepositorio repositorio;

    public ServicioInventarioImpl() {
        this.repositorio = new ProductoRepositorio();
    }

    @Override
    public void agregarProducto(String nombre, double precio, int stock) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        Producto producto = new Producto(nombre.trim(), precio, stock);
        repositorio.crear(producto);
    }

    @Override
    public void actualizarPrecio(int id, double nuevoPrecio) {
        if (nuevoPrecio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        Producto producto = repositorio.buscarPorId(id);
        if (producto == null) {
            throw new IllegalArgumentException("No existe un producto con ID: " + id);
        }

        producto.setPrecio(nuevoPrecio);
        repositorio.actualizar(producto);
    }

    @Override
    public void actualizarStock(int id, int nuevoStock) {
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        Producto producto = repositorio.buscarPorId(id);
        if (producto == null) {
            throw new IllegalArgumentException("No existe un producto con ID: " + id);
        }

        producto.setStock(nuevoStock);
        repositorio.actualizar(producto);
    }

    @Override
    public void eliminarProducto(int id) {
        repositorio.eliminar(id);
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar un nombre para buscar");
        }
        return repositorio.buscarPorNombre(nombre.trim());
    }

    @Override
    public List<Producto> listarTodos() {
        return repositorio.buscarTodos();
    }
}
