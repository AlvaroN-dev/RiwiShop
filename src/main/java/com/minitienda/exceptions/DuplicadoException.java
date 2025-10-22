package com.minitienda.exceptions;

/**
 * Excepción personalizada para registros duplicados
 * 
 * PROPÓSITO:
 * Se lanza desde la Capa de Negocio (Service) cuando se intenta crear
 * un producto cuyo nombre ya existe en la base de datos.
 * 
 * CASOS DE USO:
 * - Intentar agregar un producto con nombre que ya existe
 * - Violación de la restricción UNIQUE en la columna 'nombre'
 * 
 * FLUJO DE PROPAGACIÓN:
 * Service verifica → DAO.existePorNombre() → Service (lanza) → UI (captura)
 * 
 * PREVENCIÓN:
 * La Capa Service verifica la existencia antes de intentar insertar
 * para proporcionar un mensaje más claro que el error de base de datos.
 * 
 * EJEMPLO:
 * if (productoDAO.existePorNombre(nombre)) {
 *     throw new DuplicadoException("Ya existe un producto con el nombre: " + nombre);
 * }
 */
public class DuplicadoException extends Exception {
    
    /**
     * Constructor con mensaje descriptivo del error
     * @param mensaje Descripción del registro duplicado
     */
    public DuplicadoException(String mensaje) {
        super(mensaje);
    }
    
    /**
     * Constructor con mensaje y causa original
     * @param mensaje Descripción del registro duplicado
     * @param causa Excepción que originó este error (típicamente SQLException)
     */
    public DuplicadoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
