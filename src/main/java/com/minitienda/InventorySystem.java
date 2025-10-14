package com.minitienda;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.HashMap;

public class InventorySystem {
    private ArrayList<String> nombres;
    private double[] precios;
    private HashMap<String, Integer> stock;
    private double totalCompras;

    public InventorySystem() {
        nombres = new ArrayList<>();
        precios = new double[0];
        stock = new HashMap<>();
        totalCompras = 0.0;
    }

    // Métodos utilitarios
    public void addProducto(String nombre, double precio, int cantidad) {
        if (nombres.contains(nombre)) {
            JOptionPane.showMessageDialog(null, "Error: El producto ya existe",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        nombres.add(nombre);
        precios = expandPrecios(precios, precio);
        stock.put(nombre, cantidad);
        JOptionPane.showMessageDialog(null, "Producto agregado exitosamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    private double[] expandPrecios(double[] oldArray, double newPrice) {
        double[] newArray = new double[oldArray.length + 1];
        for (int i = 0; i < oldArray.length; i++) {
            newArray[i] = oldArray[i];
        }
        newArray[oldArray.length] = newPrice;
        return newArray;
    }

    public int indexOfNombre(String nombre) {
        return nombres.indexOf(nombre);
    }

    // Menú principal
    public void mostrarMenu() {
        while (true) {
            String[] opciones = {
                    "Agregar producto",
                    "Listar inventario",
                    "Comprar producto",
                    "Mostrar estadísticas",
                    "Buscar producto",
                    "Salir"
            };

            String seleccion = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione una opción:",
                    "Sistema de Inventario",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (seleccion == null || seleccion.equals("Salir")) {
                JOptionPane.showMessageDialog(null,
                        String.format("Total de compras: $%.2f\n¡Gracias por usar el sistema!", totalCompras),
                        "Ticket Final", JOptionPane.INFORMATION_MESSAGE);
                break;
            }

            switch (seleccion) {
                case "Agregar producto":
                    agregarProducto();
                    break;
                case "Listar inventario":
                    listarInventario();
                    break;
                case "Comprar producto":
                    comprarProducto();
                    break;
                case "Mostrar estadísticas":
                    mostrarEstadisticas();
                    break;
                case "Buscar producto":
                    buscarProducto();
                    break;
            }
        }
    }

    // Funcionalidades del menú
    private void agregarProducto() {
        try {
            String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto:");
            if (nombre == null || nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: Nombre inválido",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String precioStr = JOptionPane.showInputDialog("Ingrese el precio del producto:");
            double precio = Double.parseDouble(precioStr);
            if (precio <= 0) {
                JOptionPane.showMessageDialog(null, "Error: El precio debe ser mayor a 0",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String stockStr = JOptionPane.showInputDialog("Ingrese la cantidad en stock:");
            int cantidad = Integer.parseInt(stockStr);
            if (cantidad < 0) {
                JOptionPane.showMessageDialog(null, "Error: El stock no puede ser negativo",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            addProducto(nombre.trim(), precio, cantidad);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Entrada numérica inválida",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void listarInventario() {
        if (nombres.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El inventario está vacío",
                    "Inventario", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("Inventario:\n\n");
        for (int i = 0; i < nombres.size(); i++) {
            sb.append(String.format("Producto: %s\nPrecio: $%.2f\nStock: %d\n\n",
                    nombres.get(i), precios[i], stock.get(nombres.get(i))));
        }
        JOptionPane.showMessageDialog(null, sb.toString(),
                "Inventario", JOptionPane.INFORMATION_MESSAGE);
    }

    private void comprarProducto() {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto:");
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: Nombre inválido",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!nombres.contains(nombre.trim())) {
            JOptionPane.showMessageDialog(null, "Error: Producto no encontrado",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String cantidadStr = JOptionPane.showInputDialog("Ingrese la cantidad a comprar:");
            int cantidad = Integer.parseInt(cantidadStr);

            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(null, "Error: La cantidad debe ser mayor a 0",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int stockActual = stock.get(nombre.trim());
            if (cantidad > stockActual) {
                JOptionPane.showMessageDialog(null,
                        String.format("Error: Solo hay %d unidades en stock", stockActual),
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(null,
                    String.format("¿Confirmar compra de %d unidad(es) de %s por $%.2f?",
                            cantidad, nombre, precios[indexOfNombre(nombre.trim())] * cantidad),
                    "Confirmar Compra", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                stock.put(nombre.trim(), stockActual - cantidad);
                totalCompras += precios[indexOfNombre(nombre.trim())] * cantidad;
                JOptionPane.showMessageDialog(null, "Compra realizada exitosamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Cantidad inválida",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarEstadisticas() {
        if (precios.length == 0) {
            JOptionPane.showMessageDialog(null, "No hay productos en el inventario",
                    "Estadísticas", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        double minPrecio = precios[0];
        double maxPrecio = precios[0];
        String productoMin = nombres.get(0);
        String productoMax = nombres.get(0);

        for (int i = 1; i < precios.length; i++) {
            if (precios[i] < minPrecio) {
                minPrecio = precios[i];
                productoMin = nombres.get(i);
            }
            if (precios[i] > maxPrecio) {
                maxPrecio = precios[i];
                productoMax = nombres.get(i);
            }
        }

        String mensaje = String.format("Estadísticas:\n\nProducto más barato: %s ($%.2f)\nProducto más caro: %s ($%.2f)",
                productoMin, minPrecio, productoMax, maxPrecio);
        JOptionPane.showMessageDialog(null, mensaje,
                "Estadísticas", JOptionPane.INFORMATION_MESSAGE);
    }

    private void buscarProducto() {
        String busqueda = JOptionPane.showInputDialog("Ingrese el nombre o parte del nombre del producto:");
        if (busqueda == null || busqueda.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: Entrada inválida",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("Resultados de búsqueda:\n\n");
        boolean encontrado = false;

        for (int i = 0; i < nombres.size(); i++) {
            if (nombres.get(i).toLowerCase().contains(busqueda.trim().toLowerCase())) {
                sb.append(String.format("Producto: %s\nPrecio: $%.2f\nStock: %d\n\n",
                        nombres.get(i), precios[i], stock.get(nombres.get(i))));
                encontrado = true;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontraron productos",
                    "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, sb.toString(),
                    "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        InventorySystem sistema = new InventorySystem();
        sistema.mostrarMenu();
    }
}