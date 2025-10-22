package com.minitienda.ui;

import com.minitienda.exceptions.DatoInvalidoException;
import com.minitienda.exceptions.DuplicadoException;
import com.minitienda.exceptions.PersistenciaException;
import com.minitienda.modelo.Producto;
import com.minitienda.service.InventarioServiceImpl;
import com.minitienda.service.InventarioServiceLocal;

import javax.swing.JOptionPane;
import java.util.List;

/**
 * Clase principal de la aplicación - Capa de Presentación (UI)
 * Se comunica únicamente con la capa de negocio (Service)
 * No accede directamente a la base de datos ni a la capa DAO
 */
public class MainApp {
    
    private static InventarioServiceLocal servicioInventario;
    private static int contadorAltas = 0;
    private static int contadorBajas = 0;
    private static int contadorActualizaciones = 0;

    public static void main(String[] args) {
        // Inicializar el servicio de negocio
        servicioInventario = new InventarioServiceImpl();
        
        mostrarMenuPrincipal();
    }

    private static void mostrarMenuPrincipal() {
        int opcion;

        do {
            String menu = """
              
                 SISTEMA DE INVENTARIO - RIWISHOP     
                
                  1. Agregar producto                   
                  2. Listar inventario                  
                  3. Actualizar precio                  
                  4. Actualizar stock                   
                  5. Eliminar producto                  
                  6. Buscar producto por nombre         
                  7. Salir                              
               
                
                Seleccione una opción:""";

            try {
                String input = JOptionPane.showInputDialog(null, menu, 
                        "RiwiShop - Menú Principal", JOptionPane.QUESTION_MESSAGE);

                if (input == null) {
                    opcion = 7; // Salir si cancela
                    continue;
                }

                opcion = Integer.parseInt(input.trim());

                switch (opcion) {
                    case 1 -> agregarProducto();
                    case 2 -> listarInventario();
                    case 3 -> actualizarPrecio();
                    case 4 -> actualizarStock();
                    case 5 -> eliminarProducto();
                    case 6 -> buscarProducto();
                    case 7 -> mostrarResumenFinal();
                    default -> mostrarError("Opción inválida. Seleccione entre 1 y 7.");
                }
                
            } catch (NumberFormatException e) {
                mostrarError("Debe ingresar un número válido");
                opcion = 0;
            } catch (Exception e) {
                mostrarError("Error inesperado: " + e.getMessage());
                opcion = 0;
            }
            
        } while (opcion != 7);
    }

    // ==================== OPERACIONES DEL MENÚ ====================

    private static void agregarProducto() {
        try {
            // Solicitar nombre
            String nombre = JOptionPane.showInputDialog(null,
                    "Ingrese el nombre del producto:",
                    "Agregar Producto", JOptionPane.QUESTION_MESSAGE);

            if (nombre == null) {
                mostrarInfo("Operación cancelada");
                return;
            }

            // Solicitar precio
            String precioStr = JOptionPane.showInputDialog(null,
                    "Ingrese el precio del producto:",
                    "Agregar Producto", JOptionPane.QUESTION_MESSAGE);

            if (precioStr == null) {
                mostrarInfo("Operación cancelada");
                return;
            }

            double precio = Double.parseDouble(precioStr.trim());

            // Solicitar stock
            String stockStr = JOptionPane.showInputDialog(null,
                    "Ingrese el stock del producto:",
                    "Agregar Producto", JOptionPane.QUESTION_MESSAGE);

            if (stockStr == null) {
                mostrarInfo("Operación cancelada");
                return;
            }

            int stock = Integer.parseInt(stockStr.trim());

            // Agregar el producto a través del servicio
            Producto producto = servicioInventario.agregarProducto(nombre, precio, stock);
            
            contadorAltas++;
            mostrarExito("Producto agregado exitosamente:\n\n" + producto.toString());

        } catch (NumberFormatException e) {
            mostrarError("Error de formato: El precio y stock deben ser números válidos");
        } catch (DatoInvalidoException e) {
            mostrarError("Dato inválido: " + e.getMessage());
        } catch (DuplicadoException e) {
            mostrarError("Producto duplicado: " + e.getMessage());
        } catch (PersistenciaException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
        }
    }

    private static void listarInventario() {
        try {
            List<Producto> productos = servicioInventario.listarTodos();

            if (productos.isEmpty()) {
                mostrarInfo("No hay productos en el inventario.");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("              INVENTARIO DE PRODUCTOS                      \n");
            sb.append(String.format("%-60s \n", "Total de productos: " + productos.size()));


            for (Producto p : productos) {
                sb.append(String.format("ID: %-3d | %-30s \n", p.getId(), p.getNombre()));
                sb.append(String.format("Precio: $%-10.2f | Stock: %-10d \n",
                        p.getPrecio(), p.getStock()));
                sb.append("\n");
            }


            JOptionPane.showMessageDialog(null, sb.toString(), 
                    "Inventario de Productos", JOptionPane.INFORMATION_MESSAGE);

        } catch (PersistenciaException e) {
            mostrarError("Error al listar productos: " + e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
        }
    }

    private static void actualizarPrecio() {
        try {
            // Solicitar ID del producto
            String idStr = JOptionPane.showInputDialog(null,
                    "Ingrese el ID del producto:",
                    "Actualizar Precio", JOptionPane.QUESTION_MESSAGE);

            if (idStr == null) {
                mostrarInfo("Operación cancelada");
                return;
            }

            int id = Integer.parseInt(idStr.trim());

            // Buscar el producto para mostrar información actual
            Producto producto = servicioInventario.buscarPorId(id);
            
            if (producto == null) {
                mostrarError("No existe un producto con ID: " + id);
                return;
            }

            String mensaje = String.format(
                    "Producto: %s\nPrecio actual: $%.2f\n\nIngrese el nuevo precio:",
                    producto.getNombre(), producto.getPrecio());

            String nuevoPrecioStr = JOptionPane.showInputDialog(null, mensaje,
                    "Actualizar Precio", JOptionPane.QUESTION_MESSAGE);

            if (nuevoPrecioStr == null) {
                mostrarInfo("Operación cancelada");
                return;
            }

            double nuevoPrecio = Double.parseDouble(nuevoPrecioStr.trim());

            // Actualizar el precio a través del servicio
            servicioInventario.actualizarPrecio(id, nuevoPrecio);
            
            contadorActualizaciones++;
            mostrarExito(String.format("Precio actualizado exitosamente\n\n" +
                    "Producto: %s\nPrecio anterior: $%.2f\nPrecio nuevo: $%.2f",
                    producto.getNombre(), producto.getPrecio(), nuevoPrecio));

        } catch (NumberFormatException e) {
            mostrarError("Error de formato: El ID y el precio deben ser números válidos");
        } catch (DatoInvalidoException e) {
            mostrarError("Dato inválido: " + e.getMessage());
        } catch (PersistenciaException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
        }
    }

    private static void actualizarStock() {
        try {
            // Solicitar ID del producto
            String idStr = JOptionPane.showInputDialog(null,
                    "Ingrese el ID del producto:",
                    "Actualizar Stock", JOptionPane.QUESTION_MESSAGE);

            if (idStr == null) {
                mostrarInfo("Operación cancelada");
                return;
            }

            int id = Integer.parseInt(idStr.trim());

            // Buscar el producto para mostrar información actual
            Producto producto = servicioInventario.buscarPorId(id);
            
            if (producto == null) {
                mostrarError("No existe un producto con ID: " + id);
                return;
            }

            String mensaje = String.format(
                    "Producto: %s\nStock actual: %d unidades\n\nIngrese el nuevo stock:",
                    producto.getNombre(), producto.getStock());

            String nuevoStockStr = JOptionPane.showInputDialog(null, mensaje,
                    "Actualizar Stock", JOptionPane.QUESTION_MESSAGE);

            if (nuevoStockStr == null) {
                mostrarInfo("Operación cancelada");
                return;
            }

            int nuevoStock = Integer.parseInt(nuevoStockStr.trim());

            // Actualizar el stock a través del servicio
            servicioInventario.actualizarStock(id, nuevoStock);
            
            contadorActualizaciones++;
            mostrarExito(String.format("Stock actualizado exitosamente\n\n" +
                    "Producto: %s\nStock anterior: %d unidades\nStock nuevo: %d unidades",
                    producto.getNombre(), producto.getStock(), nuevoStock));

        } catch (NumberFormatException e) {
            mostrarError("Error de formato: El ID y el stock deben ser números válidos");
        } catch (DatoInvalidoException e) {
            mostrarError("Dato inválido: " + e.getMessage());
        } catch (PersistenciaException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
        }
    }

    private static void eliminarProducto() {
        try {
            // Solicitar ID del producto
            String idStr = JOptionPane.showInputDialog(null,
                    "Ingrese el ID del producto a eliminar:",
                    "Eliminar Producto", JOptionPane.QUESTION_MESSAGE);

            if (idStr == null) {
                mostrarInfo("Operación cancelada");
                return;
            }

            int id = Integer.parseInt(idStr.trim());

            // Buscar el producto para mostrar información antes de eliminar
            Producto producto = servicioInventario.buscarPorId(id);
            
            if (producto == null) {
                mostrarError("No existe un producto con ID: " + id);
                return;
            }

            // Confirmar eliminación
            int confirmacion = JOptionPane.showConfirmDialog(null,
                    "¿Está seguro que desea eliminar este producto?\n\n" + producto.toString(),
                    "Confirmar Eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirmacion != JOptionPane.YES_OPTION) {
                mostrarInfo("Operación cancelada");
                return;
            }

            // Eliminar el producto a través del servicio
            servicioInventario.eliminarProducto(id);
            
            contadorBajas++;
            mostrarExito("Producto eliminado exitosamente:\n\n" + producto.toString());

        } catch (NumberFormatException e) {
            mostrarError("Error de formato: El ID debe ser un número válido");
        } catch (PersistenciaException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
        }
    }

    private static void buscarProducto() {
        try {
            // Solicitar nombre para buscar
            String nombre = JOptionPane.showInputDialog(null,
                    "Ingrese el nombre del producto a buscar:",
                    "Buscar Producto", JOptionPane.QUESTION_MESSAGE);

            if (nombre == null) {
                mostrarInfo("Operación cancelada");
                return;
            }

            // Buscar productos a través del servicio
            List<Producto> productos = servicioInventario.buscarPorNombre(nombre);

            if (productos.isEmpty()) {
                mostrarInfo("No se encontraron productos con el nombre: " + nombre);
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("            RESULTADOS DE BÚSQUEDA                        \n");
            sb.append("\n");
            sb.append(String.format("%-60s \n", "Productos encontrados: " + productos.size()));

            for (Producto p : productos) {
                sb.append(String.format("ID: %-3d | %-30s \n", p.getId(), p.getNombre()));
                sb.append(String.format("Precio: $%-10.2f | Stock: %-10d \n",
                        p.getPrecio(), p.getStock()));

            }


            JOptionPane.showMessageDialog(null, sb.toString(), 
                    "Resultados de Búsqueda", JOptionPane.INFORMATION_MESSAGE);

        } catch (DatoInvalidoException e) {
            mostrarError("Dato inválido: " + e.getMessage());
        } catch (PersistenciaException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
        }
    }

    private static void mostrarResumenFinal() {
        StringBuilder sb = new StringBuilder();
        sb.append("    RESUMEN DE OPERACIONES             \n");
        sb.append("\n");
        sb.append(String.format("Productos agregados:      %-12d\n", contadorAltas));
        sb.append(String.format("Productos eliminados:     %-12d\n", contadorBajas));
        sb.append(String.format("Actualizaciones:          %-12d\n", contadorActualizaciones));
        sb.append("\n");
        sb.append("   ¡Gracias por usar RiwiShop!        \n");

        JOptionPane.showMessageDialog(null, sb.toString(), 
                "RiwiShop - Hasta luego", JOptionPane.INFORMATION_MESSAGE);
    }

    // ==================== MÉTODOS AUXILIARES PARA MENSAJES ====================

    private static void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, 
                "Error", JOptionPane.ERROR_MESSAGE);
    }

    private static void mostrarInfo(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, 
                "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
}
