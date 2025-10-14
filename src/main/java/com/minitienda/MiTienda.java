package com.minitienda;

import com.minitienda.interfaces.ServicioInventario;
import com.minitienda.modelo.Producto;
import com.minitienda.service.ServicioInventarioImpl;

import javax.swing.JOptionPane;
import java.util.List;

public class MiTienda {
    private static ServicioInventario servicio = new ServicioInventarioImpl();
    private static int contadorAltas = 0;
    private static int contadorBajas = 0;
    private static int contadorActualizaciones = 0;

    public static void main(String[] args) {
        int opcion;

        do {
            String menu = """
                === SISTEMA DE INVENTARIO ===
                1. Agregar producto
                2. Listar inventario
                3. Actualizar precio
                4. Actualizar stock
                5. Eliminar producto
                6. Buscar producto por nombre
                7. Salir
                
                Seleccione una opción:""";

            try {
                String input = JOptionPane.showInputDialog(null, menu);

                if (input == null) {
                    opcion = 7; // Salir si cancela
                    continue;
                }

                opcion = Integer.parseInt(input);

                switch (opcion) {
                    case 1 -> agregarProducto();
                    case 2 -> listarInventario();
                    case 3 -> actualizarPrecio();
                    case 4 -> actualizarStock();
                    case 5 -> eliminarProducto();
                    case 6 -> buscarProducto();
                    case 7 -> mostrarResumenFinal();
                    default -> JOptionPane.showMessageDialog(null,
                            "Opción inválida. Por favor seleccione entre 1 y 7.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Error: Debe ingresar un número válido",
                        "Error de formato", JOptionPane.ERROR_MESSAGE);
                opcion = 0;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Error inesperado: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                opcion = 0;
            }
        } while (opcion != 7);
    }

    private static void agregarProducto() {
        try {
            String nombre = JOptionPane.showInputDialog(null,
                    "Ingrese el nombre del producto:");

            if (nombre == null || nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Error: El nombre no puede estar vacío",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String precioStr = JOptionPane.showInputDialog(null,
                    "Ingrese el precio del producto:");

            if (precioStr == null || precioStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Operación cancelada",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            double precio = Double.parseDouble(precioStr);

            String stockStr = JOptionPane.showInputDialog(null,
                    "Ingrese el stock del producto:");

            if (stockStr == null || stockStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Operación cancelada",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int stock = Integer.parseInt(stockStr);

            servicio.agregarProducto(nombre, precio, stock);
            contadorAltas++;

            JOptionPane.showMessageDialog(null,
                    "✓ Producto agregado exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Error: Debe ingresar valores numéricos válidos para precio y stock",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null,
                    "Error de validación: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            String mensaje = e.getMessage();
            if (mensaje.contains("Duplicate entry") || mensaje.contains("UNIQUE")) {
                JOptionPane.showMessageDialog(null,
                        "Error: Ya existe un producto con ese nombre",
                        "Producto duplicado", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                        "Error al agregar producto: " + mensaje,
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void listarInventario() {
        try {
            List<Producto> productos = servicio.listarTodos();

            if (productos.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "No hay productos en el inventario",
                        "Inventario vacío", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            StringBuilder lista = new StringBuilder("=== INVENTARIO ===\n\n");

            for (Producto p : productos) {
                lista.append(p.toString()).append("\n");
                lista.append("─────────────────────────────────\n");
            }

            lista.append("\nTotal de productos: ").append(productos.size());

            JOptionPane.showMessageDialog(null, lista.toString(),
                    "Inventario Completo", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Error al listar inventario: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void actualizarPrecio() {
        try {
            String idStr = JOptionPane.showInputDialog(null,
                    "Ingrese el ID del producto:");

            if (idStr == null || idStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Operación cancelada",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idStr);

            String precioStr = JOptionPane.showInputDialog(null,
                    "Ingrese el nuevo precio:");

            if (precioStr == null || precioStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Operación cancelada",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            double precio = Double.parseDouble(precioStr);

            servicio.actualizarPrecio(id, precio);
            contadorActualizaciones++;

            JOptionPane.showMessageDialog(null,
                    "✓ Precio actualizado exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Error: Debe ingresar valores numéricos válidos",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al actualizar precio: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void actualizarStock() {
        try {
            String idStr = JOptionPane.showInputDialog(null,
                    "Ingrese el ID del producto:");

            if (idStr == null || idStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Operación cancelada",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idStr);

            String stockStr = JOptionPane.showInputDialog(null,
                    "Ingrese el nuevo stock:");

            if (stockStr == null || stockStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Operación cancelada",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int stock = Integer.parseInt(stockStr);

            servicio.actualizarStock(id, stock);
            contadorActualizaciones++;

            JOptionPane.showMessageDialog(null,
                    "✓ Stock actualizado exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Error: Debe ingresar valores numéricos válidos",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al actualizar stock: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void eliminarProducto() {
        try {
            String idStr = JOptionPane.showInputDialog(null,
                    "Ingrese el ID del producto a eliminar:");

            if (idStr == null || idStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Operación cancelada",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idStr);

            int confirmacion = JOptionPane.showConfirmDialog(null,
                    "¿Está seguro de eliminar el producto con ID " + id + "?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (confirmacion == JOptionPane.YES_OPTION) {
                servicio.eliminarProducto(id);
                contadorBajas++;

                JOptionPane.showMessageDialog(null,
                        "✓ Producto eliminado exitosamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Error: Debe ingresar un ID válido",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al eliminar producto: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void buscarProducto() {
        try {
            String nombre = JOptionPane.showInputDialog(null,
                    "Ingrese el nombre o parte del nombre a buscar:");

            if (nombre == null || nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Operación cancelada",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            List<Producto> productos = servicio.buscarPorNombre(nombre);

            if (productos.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "No se encontraron productos con ese nombre",
                        "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            StringBuilder resultado = new StringBuilder("=== RESULTADOS DE BÚSQUEDA ===\n\n");

            for (Producto p : productos) {
                resultado.append(p.toString()).append("\n");
                resultado.append("─────────────────────────────────\n");
            }

            resultado.append("\nProductos encontrados: ").append(productos.size());

            JOptionPane.showMessageDialog(null, resultado.toString(),
                    "Resultados", JOptionPane.INFORMATION_MESSAGE);

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Error al buscar producto: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void mostrarResumenFinal() {
        String resumen = String.format("""
            === RESUMEN DE OPERACIONES ===
            
            Productos agregados (Altas): %d
            Productos eliminados (Bajas): %d
            Actualizaciones realizadas: %d
            
            Total de operaciones: %d
            
            ¡Gracias por usar el sistema!
            """,
                contadorAltas,
                contadorBajas,
                contadorActualizaciones,
                contadorAltas + contadorBajas + contadorActualizaciones);

        JOptionPane.showMessageDialog(null, resumen,
                "Resumen Final", JOptionPane.INFORMATION_MESSAGE);
    }
}