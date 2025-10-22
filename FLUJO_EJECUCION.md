# 🔄 Flujo de Ejecución - RiwiShop

## Arquitectura por Capas con Manejo de Excepciones

Este documento detalla el flujo completo de ejecución de cada operación en RiwiShop, mostrando cómo interactúan las capas y cómo se manejan las excepciones.

---

## 📊 Diagrama de Flujo General

```
┌─────────────────────────────────────────┐
│         USUARIO (JOptionPane)           │
└──────────────┬──────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────┐
│    🎨 CAPA UI (MainApp)                 │
│    - Solicita datos al usuario          │
│    - Captura excepciones                │
│    - Muestra mensajes                   │
└──────────────┬──────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────┐
│    💼 CAPA SERVICE (InventarioService)  │
│    - Valida datos de negocio            │
│    - Lanza DatoInvalidoException        │
│    - Lanza DuplicadoException           │
│    - Propaga PersistenciaException      │
└──────────────┬──────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────┐
│    💾 CAPA DAO (ProductoDAOImpl)        │
│    - Ejecuta SQL con PreparedStatement  │
│    - Traduce SQLException               │
│    - Lanza PersistenciaException        │
└──────────────┬──────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────┐
│         🗄️ BASE DE DATOS MYSQL          │
└─────────────────────────────────────────┘
```

---

## 🔢 1. AGREGAR PRODUCTO

### Flujo Normal (Éxito)

```
USUARIO ingresa datos
    ↓
UI → JOptionPane.showInputDialog("Ingrese nombre")
    ↓
UI → JOptionPane.showInputDialog("Ingrese precio")
    ↓
UI → JOptionPane.showInputDialog("Ingrese stock")
    ↓
UI → servicioInventario.agregarProducto(nombre, precio, stock)
    ↓
SERVICE → Valida nombre (no vacío, 3-100 chars)
SERVICE → Valida precio (> 0, < 999,999.99)
SERVICE → Valida stock (>= 0, < 99,999)
SERVICE → Verifica duplicados con productoDAO.existePorNombre()
    ↓
DAO → Ejecuta SQL: "SELECT COUNT(*) FROM productos WHERE LOWER(nombre) = ?"
    ↓ (No existe)
SERVICE → Crea Producto
SERVICE → productoDAO.crear(producto)
    ↓
DAO → Ejecuta SQL: "INSERT INTO productos(nombre, precio, stock) VALUES (?, ?, ?)"
DAO → Retorna producto con ID asignado
    ↓
SERVICE → Retorna producto creado
    ↓
UI → contadorAltas++
UI → Muestra mensaje de éxito
```

### Flujo con Excepciones

#### Caso 1: Nombre inválido (vacío o muy corto)
```
UI → servicioInventario.agregarProducto("", 100.0, 10)
    ↓
SERVICE → validarNombre("")
SERVICE → throw new DatoInvalidoException("El nombre del producto no puede estar vacío")
    ↓
UI → catch (DatoInvalidoException e)
UI → mostrarError("Dato inválido: " + e.getMessage())
```

#### Caso 2: Precio inválido
```
UI → servicioInventario.agregarProducto("Laptop", -100.0, 10)
    ↓
SERVICE → validarPrecio(-100.0)
SERVICE → throw new DatoInvalidoException("El precio no puede ser negativo")
    ↓
UI → catch (DatoInvalidoException e)
UI → mostrarError("Dato inválido: " + e.getMessage())
```

#### Caso 3: Producto duplicado
```
UI → servicioInventario.agregarProducto("Laptop Dell", 1500.0, 10)
    ↓
SERVICE → Validaciones OK
SERVICE → productoDAO.existePorNombre("Laptop Dell")
    ↓
DAO → SQL: "SELECT COUNT(*) FROM productos WHERE LOWER(nombre) = LOWER('Laptop Dell')"
DAO → Retorna true
    ↓
SERVICE → throw new DuplicadoException("Ya existe un producto con el nombre: Laptop Dell")
    ↓
UI → catch (DuplicadoException e)
UI → mostrarError("Producto duplicado: " + e.getMessage())
```

#### Caso 4: Error de base de datos
```
UI → servicioInventario.agregarProducto("Mouse", 50.0, 20)
    ↓
SERVICE → Validaciones OK
SERVICE → productoDAO.crear(producto)
    ↓
DAO → try { ejecutar INSERT }
DAO → catch (SQLException e)
DAO → throw new PersistenciaException("Error al crear producto en la base de datos: " + e.getMessage())
    ↓
SERVICE → PersistenciaException se propaga hacia arriba
    ↓
UI → catch (PersistenciaException e)
UI → mostrarError("Error de base de datos: " + e.getMessage())
```

---

## 📋 2. LISTAR INVENTARIO

### Flujo Normal

```
USUARIO selecciona opción 2
    ↓
UI → servicioInventario.listarTodos()
    ↓
SERVICE → productoDAO.buscarTodos()
    ↓
DAO → SQL: "SELECT id, nombre, precio, stock FROM productos ORDER BY nombre"
DAO → ResultSet → List<Producto>
    ↓
SERVICE → Retorna List<Producto>
    ↓
UI → if (productos.isEmpty()) → Mensaje "No hay productos"
UI → else → Muestra tabla formateada con todos los productos
```

### Flujo con Excepción

```
UI → servicioInventario.listarTodos()
    ↓
SERVICE → productoDAO.buscarTodos()
    ↓
DAO → try { ejecutar SELECT }
DAO → catch (SQLException e)
DAO → throw new PersistenciaException("Error al listar productos: " + e.getMessage())
    ↓
UI → catch (PersistenciaException e)
UI → mostrarError("Error al listar productos: " + e.getMessage())
```

---

## 💰 3. ACTUALIZAR PRECIO

### Flujo Normal

```
USUARIO selecciona opción 3
    ↓
UI → JOptionPane.showInputDialog("Ingrese el ID del producto")
UI → servicioInventario.buscarPorId(id)
    ↓
SERVICE → productoDAO.buscarPorId(id)
    ↓
DAO → SQL: "SELECT id, nombre, precio, stock FROM productos WHERE id = ?"
DAO → Retorna Producto
    ↓
UI → Muestra datos actuales
UI → JOptionPane.showInputDialog("Ingrese el nuevo precio")
UI → servicioInventario.actualizarPrecio(id, nuevoPrecio)
    ↓
SERVICE → validarPrecio(nuevoPrecio)
SERVICE → productoDAO.buscarPorId(id)
SERVICE → producto.setPrecio(nuevoPrecio)
SERVICE → productoDAO.actualizar(producto)
    ↓
DAO → SQL: "UPDATE productos SET nombre = ?, precio = ?, stock = ? WHERE id = ?"
DAO → filasAfectadas > 0 → OK
    ↓
UI → contadorActualizaciones++
UI → Muestra mensaje de éxito
```

### Flujo con Excepciones

#### Caso 1: ID no existe
```
UI → servicioInventario.actualizarPrecio(999, 150.0)
    ↓
SERVICE → validarPrecio(150.0) → OK
SERVICE → producto = productoDAO.buscarPorId(999)
SERVICE → producto == null
SERVICE → throw new DatoInvalidoException("No existe un producto con ID: 999")
    ↓
UI → catch (DatoInvalidoException e)
UI → mostrarError("Dato inválido: " + e.getMessage())
```

#### Caso 2: Precio inválido
```
UI → servicioInventario.actualizarPrecio(1, 0)
    ↓
SERVICE → validarPrecio(0)
SERVICE → throw new DatoInvalidoException("El precio debe ser mayor a cero")
    ↓
UI → catch (DatoInvalidoException e)
UI → mostrarError("Dato inválido: " + e.getMessage())
```

---

## 📦 4. ACTUALIZAR STOCK

### Flujo (Similar a Actualizar Precio)

```
USUARIO → Ingresa ID → Ingresa nuevo stock
    ↓
UI → servicioInventario.actualizarStock(id, nuevoStock)
    ↓
SERVICE → validarStock(nuevoStock)
SERVICE → Busca producto
SERVICE → Actualiza stock
SERVICE → productoDAO.actualizar(producto)
    ↓
DAO → UPDATE en base de datos
    ↓
UI → contadorActualizaciones++
UI → Mensaje de éxito
```

### Excepciones
- `DatoInvalidoException`: Stock negativo o > 99,999
- `DatoInvalidoException`: ID no existe
- `PersistenciaException`: Error en UPDATE

---

## 🗑️ 5. ELIMINAR PRODUCTO

### Flujo Normal

```
USUARIO selecciona opción 5
    ↓
UI → JOptionPane.showInputDialog("Ingrese el ID")
UI → servicioInventario.buscarPorId(id)
    ↓
SERVICE → productoDAO.buscarPorId(id)
    ↓
DAO → SQL: SELECT
DAO → Retorna Producto
    ↓
UI → JOptionPane.showConfirmDialog("¿Está seguro?")
UI → if (SI) → servicioInventario.eliminarProducto(id)
    ↓
SERVICE → productoDAO.eliminar(id)
    ↓
DAO → SQL: "DELETE FROM productos WHERE id = ?"
DAO → filasAfectadas > 0 → OK
    ↓
UI → contadorBajas++
UI → Mensaje de éxito
```

### Flujo con Excepción

```
UI → servicioInventario.eliminarProducto(999)
    ↓
SERVICE → productoDAO.eliminar(999)
    ↓
DAO → DELETE ejecutado
DAO → filasAfectadas == 0
DAO → throw new PersistenciaException("No se encontró el producto con ID: 999")
    ↓
UI → catch (PersistenciaException e)
UI → mostrarError("Error de base de datos: " + e.getMessage())
```

---

## 🔍 6. BUSCAR PRODUCTO POR NOMBRE

### Flujo Normal

```
USUARIO selecciona opción 6
    ↓
UI → JOptionPane.showInputDialog("Ingrese el nombre")
UI → servicioInventario.buscarPorNombre(nombre)
    ↓
SERVICE → Valida nombre no vacío
SERVICE → productoDAO.buscarPorNombre(nombre)
    ↓
DAO → SQL: "SELECT ... WHERE nombre LIKE ? ORDER BY nombre"
DAO → stmt.setString(1, "%" + nombre + "%")
DAO → ResultSet → List<Producto>
    ↓
SERVICE → Retorna List<Producto>
    ↓
UI → if (lista.isEmpty()) → Mensaje "No se encontraron productos"
UI → else → Muestra resultados formateados
```

### Flujo con Excepciones

```
UI → servicioInventario.buscarPorNombre("")
    ↓
SERVICE → Valida nombre
SERVICE → throw new DatoInvalidoException("Debe ingresar un nombre para buscar")
    ↓
UI → catch (DatoInvalidoException e)
UI → mostrarError("Dato inválido: " + e.getMessage())
```

---

## 🚪 7. SALIR

### Flujo

```
USUARIO selecciona opción 7
    ↓
UI → mostrarResumenFinal()
    ↓
UI → Muestra:
    - Productos agregados: {contadorAltas}
    - Productos eliminados: {contadorBajas}
    - Actualizaciones: {contadorActualizaciones}
    ↓
UI → JOptionPane.showMessageDialog("¡Gracias por usar RiwiShop!")
    ↓
PROGRAMA TERMINA
```

---

## ⚠️ Resumen de Excepciones por Capa

### 🎨 Capa UI (MainApp)
- **ROL**: Captura y muestra excepciones
- **ACCIONES**:
  - `catch (DatoInvalidoException e)` → mostrarError()
  - `catch (DuplicadoException e)` → mostrarError()
  - `catch (PersistenciaException e)` → mostrarError()
  - `catch (NumberFormatException e)` → mostrarError("Formato inválido")

### 💼 Capa SERVICE (InventarioServiceImpl)
- **ROL**: Lanza excepciones de validación y propaga de persistencia
- **LANZA**:
  - `DatoInvalidoException` → Datos inválidos (validaciones de negocio)
  - `DuplicadoException` → Nombre duplicado
- **PROPAGA**:
  - `PersistenciaException` → Desde DAO hacia UI

### 💾 Capa DAO (ProductoDAOImpl)
- **ROL**: Traduce excepciones SQL
- **CAPTURA**:
  - `SQLException` → De operaciones JDBC
- **LANZA**:
  - `PersistenciaException` → Envuelve SQLException con mensaje descriptivo

---

## 🎯 Ventajas de este Flujo

✅ **Separación clara de responsabilidades**
- UI solo presenta
- Service valida lógica de negocio
- DAO maneja persistencia

✅ **Propagación de excepciones controlada**
- Cada capa maneja sus propias excepciones
- Excepciones personalizadas para cada tipo de error
- Mensajes descriptivos en cada nivel

✅ **Fácil mantenimiento**
- Cambios en validaciones solo en Service
- Cambios en SQL solo en DAO
- Cambios en UI no afectan otras capas

✅ **Testing simplificado**
- Cada capa puede probarse independientemente
- Excepciones predecibles y tipadas

---

## 📝 Ejemplo Completo de Flujo con Error

### Agregar Producto con Nombre Duplicado

```java
// 1. USUARIO ingresa datos en UI
nombre = "Laptop Dell"
precio = 1500.0
stock = 10

// 2. UI llama a SERVICE
try {
    Producto p = servicioInventario.agregarProducto(nombre, precio, stock);
    contadorAltas++;
    mostrarExito("Producto creado: " + p);
}

// 3. SERVICE valida y verifica duplicados
validarNombre("Laptop Dell");      // ✅ OK
validarPrecio(1500.0);             // ✅ OK
validarStock(10);                  // ✅ OK

if (productoDAO.existePorNombre("Laptop Dell")) {
    // 4. DAO consulta BD
    // SQL: SELECT COUNT(*) FROM productos WHERE LOWER(nombre) = LOWER('Laptop Dell')
    // Resultado: 1 (existe)
    
    // 5. SERVICE lanza excepción
    throw new DuplicadoException("Ya existe un producto con el nombre: Laptop Dell");
}

// 6. UI captura excepción
catch (DuplicadoException e) {
    // 7. UI muestra error al usuario
    mostrarError("Producto duplicado: Ya existe un producto con el nombre: Laptop Dell");
}
```

---

## 🔧 Configuración Necesaria

### Base de Datos
```sql
CREATE DATABASE riwishop;
USE riwishop;
-- Ejecutar script: src/main/resources/MiniTienda.sql
```

### application.properties
```properties
db.url=jdbc:mysql://localhost:3306/riwishop?useSSL=false&serverTimezone=UTC
db.user=root
db.password=tu_password
db.driver=com.mysql.cj.jdbc.Driver
```

### Ejecutar
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.minitienda.ui.MainApp"
```

---

¡El sistema está completamente funcional con arquitectura por capas y manejo robusto de excepciones! 🎉
