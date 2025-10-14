package com.minitienda.interfaces;

import com.minitienda.modelo.Producto;
import java.util.List;

public interface ServicioInventario {
    void agregarProducto(String nombre, double precio, int stock);
    void actualizarPrecio(int id, double nuevoPrecio);
    void actualizarStock(int id, int nuevoStock);
    void eliminarProducto(int id);
    List<Producto> buscarPorNombre(String nombre);
    List<Producto> listarTodos();
}

