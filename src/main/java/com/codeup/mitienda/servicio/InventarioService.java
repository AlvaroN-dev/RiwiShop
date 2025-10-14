/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.mitienda.servicio;

import com.codeup.mitienda.controlador.Alimento;
import com.codeup.mitienda.controlador.Electrodomestico;
import com.codeup.mitienda.controlador.Productos;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JOptionPane;

/**
 *
 * @author anonimo
 */
public class InventarioService {

    // se implementara la estructura de datos para el manejo de inventario de la tienda
    private ArrayList<Productos> productos;
    private HashMap<String, Integer> stock;
    private double[] ListaPrecio;
    private ArrayList<String> ticketCompra;
    private double totalCompra;

    // constructor que me instancia la estructura de datos
    public InventarioService() {
        productos = new ArrayList<>();
        stock = new HashMap<>();
        ListaPrecio = new double[100];
        ticketCompra = new ArrayList<>();
        totalCompra = 0.0;
    }

    public void agregarProductos() {
        try {
            // aqui es para selecionar el tipo de producto
            String[] tipos = {"Alimento", "Electrodomestico"};

            String tipoSelecionado = (String) JOptionPane.showInputDialog(
                    null, "Seleccione el producto:",
                    "Tipo de producto", JOptionPane.QUESTION_MESSAGE,
                    null, tipos, tipos[0]);

            if (tipoSelecionado == null) {
                return;
            }

            // se le solicita el nombre del prodcuto a el usuario
            String name = JOptionPane.showInputDialog("ingrese el nombre del producto: ");
            if (name == null || name.trim().isBlank()) {
                JOptionPane.showMessageDialog(null, "Error el nombre no puede ir vacio");
                return;
            }

            // se valida que los datos ingreados no este duplicado en este caso en el nombre
            if (stock.containsKey(name.toLowerCase())) {
                JOptionPane.showMessageDialog(null, "Error: el producto ya existe");
                return;
            }

            String precioSr = JOptionPane.showInputDialog("Ingrese el precio del producto");
            double precio = Double.parseDouble(precioSr);

            if (precio < 0) {
                JOptionPane.showMessageDialog(null, "El precio no puede ir negativo");
                return;
            }

            String stockSr = JOptionPane.showInputDialog("Ingres la cantidad del prodcuto: ");
            int cantidad = Integer.parseInt(stockSr);

            if (cantidad < 0) {
                JOptionPane.showMessageDialog(null, "Error: la cantidad ingresada no puede ser negativa");
                return;
            }

            // aqui se crea el producto segun su tipo
            Productos producto;

            if (tipoSelecionado.equals("Alimento")) {
                producto = new Alimento(name, precio);
            } else {
                producto = new Electrodomestico(name, precio);
            }

            // aqui se agrega a al estructura de datos que se creo
            productos.add(producto);
            stock.put(name.toLowerCase(), cantidad);

            // se actualiza la lista de los precio en el Array que nosostros se creo
            if (productos.size() <= ListaPrecio.length) {
                ListaPrecio[productos.size() - 1] = precio;
            }

            JOptionPane.showMessageDialog(null, "El producto se agrego exitosamente");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: ingrese datos numericos porfavor");
        }

    }

    // metodo para listar el inventario
    public void listarInventario() {

        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos en el inventario");
            return;
        }

        StringBuilder lista = new StringBuilder("-- inventario -- \n\n");

        // se hace un recorido de los productos
        for (Productos producto : productos) {
            String name = producto.getName();
            int cantidad = stock.get(name.toLowerCase());

            // se añade a lista con su nombre precio cantidad y descripcion
            lista.append("Producto: ").append(name).append("\n")
                    .append("Precio: $").append(String.format("%.2f", producto.getPrice())).append("\n")
                    .append("Cantidad: ").append(cantidad).append(" unidades\n")
                    .append("Descripción: ").append(producto.getDescription()).append("\n")
                    .append("------------------------\n");
        }

        JOptionPane.showMessageDialog(null, lista.toString());

    }

    // METODO PARA COMPRAR EL PRODUCTOS
    public void comprarProducto() {
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos disponibles");
            return;
        }

        // manejo de errores en la entradad de datos
        try {
            String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto a comprar:");
            if (nombre == null || nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: Debe ingresar un nombre");
                return;
            }

            String nombreLower = nombre.toLowerCase();
            if (!stock.containsKey(nombreLower)) {
                JOptionPane.showMessageDialog(null, "Error: Producto no encontrado");
                return;
            }

            int stockActual = stock.get(nombreLower);
            if (stockActual == 0) {
                JOptionPane.showMessageDialog(null, "Error: Producto sin stock");
                return;
            }

            String cantidadStr = JOptionPane.showInputDialog("Ingrese la cantidad a comprar:");
            int cantidad = Integer.parseInt(cantidadStr);

            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(null, "Error: La cantidad debe ser mayor a 0");
                return;
            }

            if (cantidad > stockActual) {
                JOptionPane.showMessageDialog(null,
                        "Error: Stock insuficiente. Disponible: " + stockActual);
                return;
            }

            // se busca el producto para obtener el precio
            Productos productoComprado = null;
            for (Productos p : productos) {
                if (p.getName().equalsIgnoreCase(nombre)) {
                    productoComprado = p;
                    break;
                }
            }

            if (productoComprado != null) {
                // Actualizar stock
                stock.put(nombreLower, stockActual - cantidad);

                //se calcula total
                double subtotal = productoComprado.getPrice() * cantidad;
                totalCompra += subtotal;

                // se agregar al ticket de copra
                String itemTicket = cantidad + "x " + productoComprado.getName()
                        + " - $" + String.format("%.2f", subtotal);
                ticketCompra.add(itemTicket);

                // se muestra el resulado de la copra realizada
                String confirmacion = "=== COMPRA REALIZADA ===\n"
                        + "Producto: " + productoComprado.getName() + "\n"
                        + "Cantidad: " + cantidad + "\n"
                        + "Precio unitario: $" + String.format("%.2f", productoComprado.getPrice()) + "\n"
                        + "Subtotal: $" + String.format("%.2f", subtotal) + "\n"
                        + "Cantidad restante: " + stock.get(nombreLower);

                JOptionPane.showMessageDialog(null, confirmacion);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese una cantidad válida");
        }
    }

    // metodo para mostrar la estadistica de los productos
    public void mostrarEstadisticas() {
        try {
            if (productos.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay productos para mostrar estadísticas");
                return;
            }

            // Variables para productos más caro y más barato
            Productos masCaro = productos.get(0);
            Productos masBarato = productos.get(0);

            // Recorrer productos para encontrar el más caro y más barato
            for (Productos p : productos) {
                if (p.getPrice() > masCaro.getPrice()) {
                    masCaro = p;
                }
                if (p.getPrice() < masBarato.getPrice()) {
                    masBarato = p;
                }
            }

            // Calcular el promedio de precios
            double precioPromedio = 0;
            for (int i = 0; i < productos.size(); i++) {
                precioPromedio += ListaPrecio[i];
            }
            precioPromedio /= productos.size();

            
            String estadisticas = "=== ESTADÍSTICAS ===\n\n"
                    + "Total de productos: " + productos.size() + "\n"
                    + "Precio promedio: $" + String.format("%.2f", precioPromedio) + "\n\n"
                    + "PRODUCTO MÁS CARO:\n"
                    + "Nombre: " + masCaro.getName() + "\n"
                    + "Precio: $" + String.format("%.2f", masCaro.getPrice()) + "\n"
                    + "Descripción: " + masCaro.getDescription() + "\n\n"
                    + "PRODUCTO MÁS BARATO:\n"
                    + "Nombre: " + masBarato.getName() + "\n"
                    + "Precio: $" + String.format("%.2f", masBarato.getPrice()) + "\n"
                    + "Descripción: " + masBarato.getDescription();

            JOptionPane.showMessageDialog(null, estadisticas);

        } catch (ArrayIndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(null, "Error: Problema con el array de precios");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage());
        }
    }

    // metodo para poder buscar un producto
    public void buscarProducto() {
        // si el producto esta vacio que no hay producto se sale de la condicion con el return
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos para buscar");
            return;
        }

        String busqueda = JOptionPane.showInputDialog("Ingrese el nombre a buscar (se permiten coincidencias parciales):");
        if (busqueda == null || busqueda.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: Debe ingresar un término de búsqueda");
            return;
        }

        StringBuilder resultados = new StringBuilder("=== RESULTADOS DE BÚSQUEDA ===\n\n");
        boolean encontrado = false;

        String busquedaLower = busqueda.toLowerCase();

        for (Productos producto : productos) {
            if (producto.getName().toLowerCase().contains(busquedaLower)) {
                encontrado = true;
                String nombre = producto.getName();
                int cantidad = stock.get(nombre.toLowerCase());

                resultados.append("Producto: ").append(nombre).append("\n")
                        .append("Precio: $").append(String.format("%.2f", producto.getPrice())).append("\n")
                        .append("Cantidad: ").append(cantidad).append(" unidades\n")
                        .append("Descripción: ").append(producto.getDescription()).append("\n")
                        .append("------------------------\n");
            }
        }

        if (!encontrado) {
            resultados.append("No se encontraron productos que coincidan con: ").append(busqueda);
        }

        JOptionPane.showMessageDialog(null, resultados.toString());
    }

    // metodo para mostrar todo el resultado final de la compra 
    public void mostrarTicketFinal() {
        if (ticketCompra.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se realizaron compras");
            return;
        }

        StringBuilder ticket = new StringBuilder("=== TICKET FINAL ===\n\n");
        ticket.append("COMPRAS REALIZADAS:\n");

        for (String item : ticketCompra) {
            ticket.append("• ").append(item).append("\n");
        }

        ticket.append("\n");
        ticket.append("TOTAL FINAL: $").append(String.format("%.2f", totalCompra));
        ticket.append("\n\n¡Gracias por su compra!");

        JOptionPane.showMessageDialog(null, ticket.toString());
    }

}
