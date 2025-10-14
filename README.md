# Sistema de Inventario

## 📋 Descripción General
El **Sistema de Inventario** es una aplicación de escritorio desarrollada en Java que proporciona una solución completa para la gestión eficiente de inventarios de productos. La aplicación implementa estructuras de datos fundamentales de Java (`ArrayList`, arreglos primitivos y `HashMap`) para optimizar el almacenamiento y recuperación de información, mientras ofrece una interfaz intuitiva basada en `JOptionPane` completamente en español.

## ✨ Características Principales

### 🔹 Gestión de Productos
- **Agregar producto**: Incorpora nuevos productos al inventario con validación automática de duplicados
- **Listar inventario**: Visualiza el catálogo completo con detalles de nombre, precio y disponibilidad
- **Buscar producto**: Sistema de búsqueda inteligente que permite encontrar productos mediante coincidencias parciales

### 🔹 Operaciones Comerciales
- **Comprar producto**: Procesa transacciones de compra con actualización automática de stock y registro acumulativo de ventas
- **Mostrar estadísticas**: Genera reportes instantáneos identificando los productos de mayor y menor precio

### 🔹 Seguridad y Validación
- Sistema robusto de validación de entradas numéricas
- Manejo de excepciones con mensajes descriptivos en español
- Prevención de datos inconsistentes (precios/cantidades negativas, nombres vacíos)
- Ticket de cierre con resumen de ventas totales

## 🛠️ Requisitos del Sistema

### Software Necesario
- **Java Development Kit (JDK)**: Versión 8 o superior
- **Entorno de desarrollo** (opcional):
  - IntelliJ IDEA
  - Eclipse
  - NetBeans
  - O compilación directa desde línea de comandos

### Dependencias
✅ **Sin dependencias externas** - Utiliza únicamente bibliotecas estándar de Java (`javax.swing.JOptionPane`)

## 🚀 Instalación

1. **Obtener el código fuente**
   ```bash
   # Clona el repositorio o descarga InventorySystem.java
   git clone [URL_DEL_REPOSITORIO]
   ```

2. **Verificar instalación de JDK**
   ```bash
   java -version
   ```

3. **Compilar el programa**
   ```bash
   javac InventorySystem.java
   ```

4. **Ejecutar la aplicación**
   ```bash
   java InventorySystem
   ```

## 📖 Guía de Uso

### Menú Principal
Al iniciar la aplicación, se presenta un menú interactivo con seis opciones:

1. **Agregar producto** - Registrar nuevos artículos
2. **Listar inventario** - Ver catálogo completo
3. **Comprar producto** - Procesar transacciones
4. **Mostrar estadísticas** - Análisis de precios
5. **Buscar producto** - Localizar artículos específicos
6. **Salir** - Cerrar con resumen de ventas

### Flujo de Trabajo
1. Selecciona una opción mediante el cuadro de diálogo
2. Completa los datos solicitados en los prompts secuenciales
3. El sistema confirmará operaciones exitosas o mostrará mensajes de error descriptivos
4. Al finalizar la sesión, se generará un ticket con el total acumulado de ventas

## 🏗️ Arquitectura Técnica

### Estructuras de Datos
```java
ArrayList<String> nombres      // Almacenamiento dinámico de nombres de productos
double[] precios               // Arreglo sincronizado con precios
HashMap<String, Integer> stock // Mapeo eficiente de inventario
```

### Métodos Principales

| Método | Funcionalidad |
|--------|---------------|
| `addProducto()` | Registra productos con validación completa |
| `expandPrecios()` | Gestión dinámica del arreglo de precios |
| `indexOfNombre()` | Búsqueda optimizada por nombre |
| `mostrarMenu()` | Controlador principal de la interfaz |
| `buscarProducto()` | Motor de búsqueda con coincidencias parciales |

### Sistema de Validación
- Manejo de `NumberFormatException` para entradas no numéricas
- Validación de rangos (sin valores negativos)
- Verificación de campos obligatorios
- Prevención de duplicados en el inventario

## 💡 Ejemplo de Sesión Completa

```
1. Agregar Producto
   └─ Nombre: "Laptop Dell Inspiron"
   └─ Precio: $1,200.50
   └─ Stock: 10 unidades
   ✓ Producto agregado exitosamente

2. Agregar Producto
   └─ Nombre: "Mouse Inalámbrico"
   └─ Precio: $25.99
   └─ Stock: 50 unidades
   ✓ Producto agregado exitosamente

3. Listar Inventario
   📦 Inventario completo (2 productos)

4. Comprar Producto
   └─ Producto: "Laptop Dell Inspiron"
   └─ Cantidad: 2
   └─ Total: $2,401.00
   ✓ Compra procesada - Stock actualizado: 8 unidades

5. Buscar Producto
   └─ Búsqueda: "lap"
   🔍 Resultado: Laptop Dell Inspiron ($1,200.50 - 8 en stock)

6. Mostrar Estadísticas
   📊 Más barato: Mouse Inalámbrico ($25.99)
   📊 Más caro: Laptop Dell Inspiron ($1,200.50)

7. Salir
   🧾 Total de ventas en sesión: $2,401.00
   ¡Gracias por usar el Sistema de Inventario!
```

## ✅ Ventajas del Sistema

- **Interfaz amigable**: Diálogos intuitivos en español
- **Sin base de datos**: Funcionamiento independiente sin configuración adicional
- **Código limpio**: Estructura modular fácil de mantener
- **Validación robusta**: Prevención de errores comunes
- **Portable**: Ejecutable en cualquier sistema con JVM

## 🔮 Posibles Mejoras Futuras

- 🔄 Persistencia de datos (serialización o base de datos)
- 🖥️ Interfaz gráfica Swing/JavaFX más completa
- 📊 Reportes exportables (PDF, Excel)
- 👥 Sistema de usuarios y permisos
- 🔔 Alertas de stock mínimo
- 📈 Gráficos de ventas y estadísticas avanzadas

---

**Versión**: 1.0  
**Lenguaje**: Java 8+  
**Última actualización**: Octubre 2025
