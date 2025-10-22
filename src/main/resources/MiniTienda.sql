-- ========================================
-- RiwiShop - Sistema de Inventario
-- Script de Base de Datos MySQL
-- ========================================

-- Crear la base de datos si no existe
CREATE DATABASE IF NOT EXISTS riwishop;
USE riwishop;

-- ========================================
-- Tabla: productos
-- ========================================
DROP TABLE IF EXISTS `productos`;

CREATE TABLE `productos` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(100) NOT NULL,
  `precio` DECIMAL(10,2) NOT NULL,
  `stock` INT NOT NULL DEFAULT 0,
  `fecha_creacion` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  `fecha_actualizacion` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_nombre` (`nombre`),
  
  -- Índices para mejorar el rendimiento
  KEY `idx_nombre` (`nombre`),
  KEY `idx_precio` (`precio`),
  KEY `idx_stock` (`stock`),
  
  -- Restricciones de validación
  CONSTRAINT `chk_precio_positivo` CHECK (`precio` >= 0),
  CONSTRAINT `chk_stock_positivo` CHECK (`stock` >= 0)
  
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci 
  COMMENT='Tabla de productos del inventario RiwiShop';
