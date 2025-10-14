/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.codeup.mitienda;

import com.codeup.mitienda.servicio.InventarioService;
import javax.swing.JOptionPane;

/**
 *
 * @author anonimo
 */
public class Mitienda {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        InventarioService inventario = new InventarioService();
        int opcion;
        do {
            String menu = """
                === SISTEMA DE INVENTARIO ===
                1. Agregar producto
                2. Listar inventario
                3. Comprar producto
                4. Estadísticas
                5. Buscar producto
                6. Salir
                
                Seleccione una opción:""";
            
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
                
                switch (opcion) {
                    case 1 -> inventario.agregarProductos();
                    case 2 -> inventario.listarInventario();
                    case 3 -> inventario.comprarProducto();
                    case 4 -> inventario.mostrarEstadisticas();
                    case 5 -> inventario.buscarProducto();
                    case 6 -> {
                       inventario.mostrarTicketFinal();
                        JOptionPane.showMessageDialog(null, "¡Gracias por usar el sistema!");
                    }
                    default -> JOptionPane.showMessageDialog(null, "Opción inválida");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido");
                opcion = 0;
            }
        } while (opcion != 6);
        
    }
}
