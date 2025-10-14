# 🛒 RiwiShop - Sistema de Inventario

## 📋 Descripción General

**RiwiShop** es un sistema de gestión de inventario desarrollado en Java que permite administrar productos de diferentes categorías (Alimentos y Electrodomésticos) de manera eficiente. La aplicación implementa principios de Programación Orientada a Objetos (POO) y utiliza estructuras de datos avanzadas para optimizar el manejo de información.

El sistema ofrece una interfaz gráfica intuitiva mediante `JOptionPane`, proporcionando una experiencia de usuario amigable para la gestión completa de un inventario comercial.

## ✨ Características Principales

### 🏗️ Arquitectura Orientada a Objetos
- **Herencia y Polimorfismo**: Clase abstracta `Productos` con implementaciones específicas
- **Encapsulación**: Gestión de datos mediante métodos getter y abstracción
- **Tipos de Productos**:
  - 🍎 **Alimentos**: Productos de consumo
  - 🔌 **Electrodomésticos**: Equipos electrónicos

### 📦 Gestión de Inventario
- ✅ **Agregar productos**: Registro de nuevos artículos con categorización automática
- 📋 **Listar inventario**: Visualización completa del catálogo con detalles
- 🛍️ **Sistema de compras**: Procesamiento de transacciones con actualización de stock
- 📊 **Estadísticas avanzadas**: Análisis de precios (promedio, máximo, mínimo)
- 🔍 **Búsqueda inteligente**: Localización de productos por coincidencias parciales
- 🧾 **Ticket de compra**: Registro detallado de todas las transacciones

### 🛡️ Validaciones Robustas
- Prevención de productos duplicados
- Validación de entradas numéricas
- Control de stock (sin ventas en negativo)
- Manejo de excepciones con mensajes descriptivos
- Validación de nombres vacíos

## 🛠️ Requisitos del Sistema

### Software Necesario
- **Java Development Kit (JDK)**: Versión 8 o superior
- **IDE Recomendado**: 
  - NetBeans (configuración por defecto del proyecto)
  - IntelliJ IDEA
  - Eclipse
  - Visual Studio Code con Java Extension Pack

### Dependencias
✅ **Sin dependencias externas** - Utiliza únicamente:
- `javax.swing.JOptionPane` (interfaz gráfica)
- `java.util.ArrayList` (gestión dinámica de productos)
- `java.util.HashMap` (control de stock)

## 📁 Estructura del Proyecto

```
RiwiShop/
│
├── src/
│   └── com/
│       └── codeup/
│           └── mitienda/
│               ├── Mitienda.java                    # Clase principal (Main)
│               │
│               ├── controlador/
│               │   ├── Productos.java               # Clase abstracta base
│               │   ├── Alimento.java                # Producto tipo Alimento
│               │   └── Electrodomestico.java        # Producto tipo Electrodoméstico
│               │
│               └── servicio/
│                   └── InventarioService.java       # Lógica de negocio
│
└── README.md
```

## 🚀 Instalación y Ejecución

### Opción 1: Desde NetBeans

1. **Abrir el proyecto**
   ```bash
   File → Open Project → Seleccionar carpeta RiwiShop
   ```

2. **Ejecutar**
   ```
   Click derecho en Mitienda.java → Run File
   ```

### Opción 2: Compilación Manual

1. **Clonar el repositorio**
   ```bash
   git clone https://github.com/AlvaroN-dev/RiwiShop.git
   cd RiwiShop
   ```

2. **Compilar desde la raíz del proyecto**
   ```bash
   javac -d bin src/com/codeup/mitienda/**/*.java
   ```

3. **Ejecutar la aplicación**
   ```bash
   java -cp bin com.codeup.mitienda.Mitienda
   ```

### Opción 3: Desde IDE (Eclipse/IntelliJ)

1. Importar como proyecto Java existente
2. Configurar la ruta del JDK
3. Ejecutar `Mitienda.java` como aplicación Java

## 📖 Guía de Uso

### Menú Principal

```
=== SISTEMA DE INVENTARIO ===
1. Agregar producto
2. Listar inventario
3. Comprar producto
4. Estadísticas
5. Buscar producto
6. Salir
```

### Flujo de Trabajo Típico

#### 1️⃣ Agregar Producto
1. Seleccionar opción **1**
2. Elegir tipo: `Alimento` o `Electrodomestico`
3. Ingresar:
   - Nombre del producto
   - Precio (número decimal)
   - Cantidad en stock (número entero)
4. Confirmación de registro exitoso

#### 2️⃣ Listar Inventario
- Visualiza todos los productos con:
  - Nombre
  - Precio formateado
  - Cantidad disponible
  - Descripción según categoría

#### 3️⃣ Comprar Producto
1. Ingresar nombre del producto
2. Especificar cantidad a comprar
3. Sistema valida stock disponible
4. Muestra confirmación con:
   - Precio unitario
   - Subtotal
   - Stock restante
5. Actualiza ticket de compra

#### 4️⃣ Ver Estadísticas
Muestra automáticamente:
- Total de productos registrados
- Precio promedio del inventario
- Producto más caro (con detalles)
- Producto más barato (con detalles)

#### 5️⃣ Buscar Producto
- Búsqueda por coincidencias parciales
- No distingue mayúsculas/minúsculas
- Ejemplo: buscar "arr" encuentra "Arroz", "Arrocera", etc.

#### 6️⃣ Salir
- Genera ticket final con:
  - Resumen de todas las compras
  - Total acumulado
  - Mensaje de despedida

## 🏗️ Arquitectura Técnica

### Diagrama de Clases

```
┌─────────────────┐
│   Productos     │ (Abstract)
├─────────────────┤
│ - name: String  │
│ - price: double │
├─────────────────┤
│ + getName()     │
│ + getPrice()    │
│ + getDescription()* │
└────────┬────────┘
         │
    ┌────┴────┐
    │         │
┌───▼──┐  ┌──▼────────────┐
│Alimento│  │Electrodomestico│
└───────┘  └────────────────┘
```

### Estructuras de Datos

| Estructura | Tipo | Propósito |
|------------|------|-----------|
| `productos` | `ArrayList<Productos>` | Almacenamiento dinámico de objetos producto |
| `stock` | `HashMap<String, Integer>` | Mapeo nombre → cantidad disponible |
| `ListaPrecio` | `double[]` | Arreglo de precios para cálculos estadísticos |
| `ticketCompra` | `ArrayList<String>` | Registro de transacciones |
| `totalCompra` | `double` | Acumulador de ventas de la sesión |

### Métodos Principales - InventarioService

| Método | Descripción | Validaciones |
|--------|-------------|--------------|
| `agregarProductos()` | Registra nuevos productos | Duplicados, precios/stock negativos, campos vacíos |
| `listarInventario()` | Muestra catálogo completo | Verifica inventario vacío |
| `comprarProducto()` | Procesa ventas | Stock suficiente, cantidades válidas |
| `mostrarEstadisticas()` | Calcula métricas | Inventario no vacío |
| `buscarProducto()` | Búsqueda por nombre | Coincidencias parciales case-insensitive |
| `mostrarTicketFinal()` | Genera resumen de ventas | Verifica existencia de compras |

## 💡 Ejemplo de Sesión Completa

```
Usuario inicia RiwiShop
↓
[Opción 1] Agregar producto
  → Tipo: Alimento
  → Nombre: "Arroz Diana"
  → Precio: 3500.00
  → Stock: 50
  ✓ Producto agregado exitosamente

[Opción 1] Agregar producto
  → Tipo: Electrodomestico
  → Nombre: "Licuadora Oster"
  → Precio: 89000.00
  → Stock: 10
  ✓ Producto agregado exitosamente

[Opción 2] Listar inventario
  📦 Muestra:
     • Arroz Diana - $3,500.00 (50 unidades)
     • Licuadora Oster - $89,000.00 (10 unidades)

[Opción 3] Comprar producto
  → Producto: "Arroz Diana"
  → Cantidad: 5
  ✓ Compra realizada
     Subtotal: $17,500.00
     Stock restante: 45

[Opción 4] Estadísticas
  📊 Total productos: 2
  📊 Precio promedio: $46,250.00
  📊 Más caro: Licuadora Oster ($89,000.00)
  📊 Más barato: Arroz Diana ($3,500.00)

[Opción 5] Buscar producto
  → Búsqueda: "arr"
  🔍 Encontrado: Arroz Diana ($3,500.00 - 45 unidades)

[Opción 6] Salir
  🧾 TICKET FINAL
     • 5x Arroz Diana - $17,500.00
     
     TOTAL FINAL: $17,500.00
     ¡Gracias por su compra!
```

## 🎯 Principios de Diseño Aplicados

### SOLID
- **Single Responsibility**: Cada clase tiene una responsabilidad única
  - `Productos`: Define estructura base
  - `InventarioService`: Gestiona lógica de negocio
  - `Mitienda`: Controla flujo principal

- **Open/Closed**: Fácil extensión sin modificar código existente
  - Nuevos tipos de productos solo requieren heredar de `Productos`

- **Liskov Substitution**: Los subtipos pueden sustituir a su tipo base
  - Cualquier `Productos` puede usar `getDescription()`

### Patrones de Diseño
- **Template Method**: Método abstracto `getDescription()` implementado por subclases
- **Service Layer**: `InventarioService` como capa de servicios

## ⚠️ Manejo de Errores

El sistema maneja las siguientes excepciones:

| Excepción | Causa | Mensaje al Usuario |
|-----------|-------|-------------------|
| `NumberFormatException` | Entrada no numérica | "Error: Ingrese datos numéricos por favor" |
| `ArrayIndexOutOfBoundsException` | Error en array de precios | "Error: Problema con el array de precios" |
| Validación de negocio | Stock insuficiente | "Error: Stock insuficiente. Disponible: X" |
| Validación de negocio | Producto duplicado | "Error: el producto ya existe" |

## 🔮 Mejoras Futuras

### Corto Plazo
- [ ] Persistencia de datos (base de datos H2/MySQL)
- [ ] Exportar ticket en formato PDF
- [ ] Agregar categoría "Ropa"
- [ ] Sistema de descuentos por cantidad

### Mediano Plazo
- [ ] Interfaz gráfica con JavaFX/Swing completo
- [ ] Reportes de ventas por período
- [ ] Sistema de usuarios y roles
- [ ] Alertas de stock mínimo

### Largo Plazo
- [ ] API REST con Spring Boot
- [ ] Aplicación web con Angular/React
- [ ] Sistema de proveedores
- [ ] Integración con pasarelas de pago
