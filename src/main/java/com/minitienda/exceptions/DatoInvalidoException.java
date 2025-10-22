package com.minitienda.exceptions;

/**
 * Excepción personalizada para datos inválidos o vacíos
 * 
 * PROPÓSITO:
 * Se lanza desde la Capa de Negocio (Service) cuando los datos no cumplen
 * con las reglas de validación del negocio.
 * 
 * CASOS DE USO:
 * - Nombre del producto vacío o null
 * - Nombre con menos de 3 caracteres
 * - Nombre con más de 100 caracteres
 * - Precio menor o igual a cero
 * - Precio mayor a $999,999.99
 * - Stock negativo
 * - Stock mayor a 99,999 unidades
 * - ID de producto que no existe
 * 
 * FLUJO DE PROPAGACIÓN:
 * Service (lanza) → UI (captura y muestra mensaje amigable)
 * 
 * EJEMPLO:
 * throw new DatoInvalidoException("El precio no puede ser negativo");
 */
public class DatoInvalidoException extends Exception {
    
    /**
     * Constructor con mensaje descriptivo del error
     * @param mensaje Descripción del dato inválido
     */
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
    
    /**
     * Constructor con mensaje y causa original
     * @param mensaje Descripción del dato inválido
     * @param causa Excepción que originó este error
     */
    public DatoInvalidoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
