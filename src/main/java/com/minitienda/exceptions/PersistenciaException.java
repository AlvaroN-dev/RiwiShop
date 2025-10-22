package com.minitienda.exceptions;

/**
 * Excepción personalizada para errores de persistencia
 * 
 * PROPÓSITO:
 * Encapsula los errores SQL (SQLException) que ocurren en la Capa DAO
 * sin exponer detalles técnicos de la base de datos a las capas superiores.
 * 
 * CASOS DE USO:
 * - Error de conexión a la base de datos
 * - Error al ejecutar sentencias SQL
 * - Violación de restricciones de integridad
 * - Registro no encontrado al actualizar/eliminar
 * - Timeout de base de datos
 * - Problemas de red con el servidor de BD
 * 
 * FLUJO DE PROPAGACIÓN:
 * DAO captura SQLException → DAO traduce a PersistenciaException → 
 * Service (propaga) → UI (captura y muestra mensaje amigable)
 * 
 * VENTAJAS:
 * - Oculta detalles técnicos de SQL al usuario
 * - Permite un manejo uniforme de errores de persistencia
 * - Facilita el cambio de tecnología de persistencia en el futuro
 * - Proporciona mensajes más amigables para el usuario
 * 
 * EJEMPLO:
 * try {
 *     // operación SQL
 * } catch (SQLException e) {
 *     throw new PersistenciaException("Error al crear producto: " + e.getMessage(), e);
 * }
 */
public class PersistenciaException extends Exception {
    
    /**
     * Constructor con mensaje descriptivo del error
     * @param mensaje Descripción del error de persistencia
     */
    public PersistenciaException(String mensaje) {
        super(mensaje);
    }
    
    /**
     * Constructor con mensaje y causa original (SQLException)
     * Este constructor es el más utilizado para mantener la traza completa del error
     * @param mensaje Descripción amigable del error
     * @param causa SQLException original que causó el problema
     */
    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
