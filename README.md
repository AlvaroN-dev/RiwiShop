# � RiwiShop - Sistema de Inventario con Arquitectura por Capas

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.8+-red.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-Educational-green.svg)]()

Sistema de gestión de inventario implementado con **Arquitectura por Capas**, **JDBC**, **Excepciones Personalizadas** y **JOptionPane** para la interfaz de usuario.

---

## 🌳 Árbol de Directorios

```
RiwiShop/
│
├── 📄 pom.xml                          # Configuración Maven
├── 📄 README.md                        # Este archivo
├── 📄 ARQUITECTURA.md                  # Documentación de arquitectura
├── 📄 FLUJO_EJECUCION.md              # Flujos detallados
├── 📄 PRUEBAS.md                       # Plan de pruebas
├── 📄 VERIFICACION_COMPLETA.md        # Checklist de requisitos
├── 📄 .gitignore                       # Archivos ignorados
│
├── 📄 compilar.bat                     # Script para compilar
├── 📄 ejecutar.bat                     # Script para ejecutar
├── 📄 compilar-y-ejecutar.bat         # Script combinado
├── 📄 crear-jar.bat                    # Script para crear JAR
│
├── 📂 src/
│   ├── 📂 main/
│   │   ├── 📂 java/
│   │   │   └── 📂 com/
│   │   │       └── 📂 minitienda/
│   │   │           │
│   │   │           ├── 📂 ui/                      # 🎨 CAPA DE PRESENTACIÓN
│   │   │           │   └── 📄 MainApp.java
│   │   │           │       └── Menú JOptionPane, captura excepciones
│   │   │           │
│   │   │           ├── 📂 service/                 # 💼 CAPA DE NEGOCIO
│   │   │           │   ├── � InventarioServiceLocal.java
│   │   │           │   │   └── Interface del servicio
│   │   │           │   └── 📄 InventarioServiceImpl.java
│   │   │           │       └── Validaciones y lógica de negocio
│   │   │           │
│   │   │           ├── 📂 dao/                     # 💾 CAPA DE DATOS
│   │   │           │   ├── 📄 ProductoDAO.java
│   │   │           │   │   └── Interface DAO
│   │   │           │   └── 📄 ProductoDAOImpl.java
│   │   │           │       └── CRUD con JDBC, PreparedStatement
│   │   │           │
│   │   │           ├── 📂 modelo/                  # 📊 CAPA DE DOMINIO
│   │   │           │   └── 📄 Producto.java
│   │   │           │       └── Entidad de dominio (id, nombre, precio, stock)
│   │   │           │
│   │   │           ├── 📂 exceptions/              # ⚠️ EXCEPCIONES PERSONALIZADAS
│   │   │           │   ├── � DatoInvalidoException.java
│   │   │           │   │   └── Datos inválidos o vacíos
│   │   │           │   ├── 📄 DuplicadoException.java
│   │   │           │   │   └── Nombre de producto duplicado
│   │   │           │   └── 📄 PersistenciaException.java
│   │   │           │       └── Errores de base de datos
│   │   │           │
│   │   │           └── 📂 config/                  # ⚙️ CONFIGURACIÓN
│   │   │               └── 📄 ConnectionFactory.java
│   │   │                   └── Factory para conexiones JDBC
│   │   │
│   │   └── 📂 resources/
│   │       ├── 📄 application.properties           # Configuración de BD
│   │       └── 📄 MiniTienda.sql                   # Script de base de datos
│   │
│   └── 📂 test/
│       └── 📂 java/                               # (Tests unitarios)
│
└── 📂 target/                                      # Archivos compilados
    └── 📄 riwishop-jdbc-1.0.0.jar                 # JAR ejecutable
```

---

## 🏗️ Arquitectura del Sistema

### Diagrama de Capas

```
┌─────────────────────────────────────────────────────────────┐
│                    USUARIO (JOptionPane)                     │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│  🎨 CAPA DE PRESENTACIÓN (UI)                               │
│  📦 com.minitienda.ui.MainApp                               │
│  ✅ Solicita datos al usuario                               │
│  ✅ Captura y muestra excepciones                           │
│  ✅ Solo comunica con Service                               │
│  ❌ NO accede a DAO ni Base de Datos                        │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│  💼 CAPA DE NEGOCIO (SERVICE)                               │
│  📦 com.minitienda.service                                  │
│  - InventarioServiceLocal (Interface)                       │
│  - InventarioServiceImpl (Implementación)                   │
│  ✅ Validaciones de negocio                                 │
│  ✅ Lanza DatoInvalidoException                             │
│  ✅ Lanza DuplicadoException                                │
│  ✅ Propaga PersistenciaException                           │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│  💾 CAPA DE DATOS (DAO)                                     │
│  📦 com.minitienda.dao                                      │
│  - ProductoDAO (Interface)                                  │
│  - ProductoDAOImpl (Implementación)                         │
│  ✅ Operaciones CRUD con JDBC                               │
│  ✅ PreparedStatement                                       │
│  ✅ Try-with-resources                                      │
│  ✅ Traduce SQLException → PersistenciaException            │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│              🗄️ BASE DE DATOS MYSQL                         │
│              Tabla: productos                                │
└─────────────────────────────────────────────────────────────┘
```

---

## 📦 Contenido de Cada Capa

### 🎨 Capa de Presentación (UI)

#### `ui/MainApp.java`
```java
✅ Clase principal con main()
✅ Menú interactivo con JOptionPane
✅ Captura todas las excepciones personalizadas
✅ Muestra mensajes amigables al usuario
✅ Contadores de operaciones (altas, bajas, actualizaciones)
✅ Resumen final al salir
❌ NO accede directamente a DAO ni Base de Datos
```

**Responsabilidades:**
- Interacción con el usuario
- Presentación de información
- Captura de excepciones
- Control de flujo del menú

---

### 💼 Capa de Negocio (Service)

#### `service/InventarioServiceLocal.java` (Interface)
```java
✅ Define el contrato de operaciones de negocio
✅ Métodos: agregarProducto, actualizarPrecio, actualizarStock,
            eliminarProducto, buscarPorNombre, listarTodos
```

#### `service/InventarioServiceImpl.java` (Implementación)
```java
✅ Implementa lógica de negocio
✅ Validaciones:
   - Nombre: no vacío, 3-100 caracteres
   - Precio: > 0, <= $999,999.99
   - Stock: >= 0, <= 99,999 unidades
✅ Verifica duplicados antes de insertar
✅ Lanza DatoInvalidoException para validaciones
✅ Lanza DuplicadoException para nombres repetidos
✅ Propaga PersistenciaException desde DAO
```

**Responsabilidades:**
- Validaciones de reglas de negocio
- Coordinación de operaciones
- Lanzamiento de excepciones de negocio

---

### 💾 Capa de Datos (DAO)

#### `dao/ProductoDAO.java` (Interface)
```java
✅ Define operaciones CRUD
✅ Métodos: crear, buscarPorId, buscarTodos, buscarPorNombre,
            actualizar, eliminar, existePorNombre
✅ Todos los métodos lanzan PersistenciaException
```

#### `dao/ProductoDAOImpl.java` (Implementación)
```java
✅ Implementa CRUD con JDBC
✅ PreparedStatement en todas las consultas
✅ Try-with-resources para gestión de recursos
✅ Traduce SQLException a PersistenciaException
✅ Mapea ResultSet a objetos Producto
```

**SQL Implementado:**
```sql
-- CREATE
INSERT INTO productos(nombre, precio, stock) VALUES (?, ?, ?)

-- READ
SELECT id, nombre, precio, stock FROM productos WHERE id = ?
SELECT id, nombre, precio, stock FROM productos ORDER BY nombre
SELECT ... WHERE nombre LIKE ? ORDER BY nombre
SELECT COUNT(*) FROM productos WHERE LOWER(nombre) = LOWER(?)

-- UPDATE
UPDATE productos SET nombre = ?, precio = ?, stock = ? WHERE id = ?

-- DELETE
DELETE FROM productos WHERE id = ?
```

**Responsabilidades:**
- Ejecución de sentencias SQL
- Mapeo de datos
- Gestión de conexiones
- Traducción de excepciones SQL

---

### 📊 Capa de Dominio (Model)

#### `modelo/Producto.java`
```java
✅ Clase POJO (Plain Old Java Object)
✅ Atributos: id, nombre, precio, stock
✅ Constructores: vacío, parcial, completo
✅ Getters y Setters
✅ toString() formateado
```

**Responsabilidades:**
- Representar la entidad de negocio
- Almacenar datos
- Proporcionar acceso a atributos

---

### ⚠️ Excepciones Personalizadas

#### `exceptions/DatoInvalidoException.java`
```java
📝 Se lanza cuando: 
   - Nombre vacío o muy corto/largo
   - Precio <= 0 o muy grande
   - Stock negativo o muy grande
   - ID no existe

🔄 Flujo: Service → UI
```

#### `exceptions/DuplicadoException.java`
```java
📝 Se lanza cuando:
   - Nombre de producto ya existe en BD
   - Violación de restricción UNIQUE

🔄 Flujo: Service → UI
```

#### `exceptions/PersistenciaException.java`
```java
📝 Se lanza cuando:
   - SQLException en operaciones CRUD
   - Error de conexión a BD
   - Timeout de base de datos
   - Registro no encontrado

🔄 Flujo: DAO → Service → UI
```

---

### ⚙️ Configuración

#### `config/ConnectionFactory.java`
```java
✅ Factory para conexiones JDBC
✅ Carga application.properties
✅ Gestiona el driver MySQL
✅ Método estático getConnection()
✅ Método testConnection() para verificar
```

#### `resources/application.properties`
```properties
db.url=jdbc:mysql://localhost:3306/riwishop?useSSL=false&serverTimezone=UTC
db.user=root
db.password=tu_password
db.driver=com.mysql.cj.jdbc.Driver
```

#### `resources/MiniTienda.sql`
```sql
✅ Crear base de datos riwishop
✅ Crear tabla productos con constraints
✅ Índices para optimización
✅ Datos de prueba (opcional)
```

---

## 🔹 Archivos de Configuración

#### `pom.xml`
```xml
✅ Configuración Maven
✅ Dependencias: MySQL Connector J 8.2.0
✅ Plugins: compiler (Java 17), jar, shade
✅ Main class: com.minitienda.ui.MainApp
```

#### `.gitignore`
```
target/
*.class
dependency-reduced-pom.xml
.idea/
.vscode/
*.iml
```

---

## 🚀 Instalación y Configuración

### 1️⃣ Prerrequisitos

- ☕ **Java 17** o superior
- 🗄️ **MySQL 8.0** o superior
- 📦 **Maven 3.8** o superior
- 🔧 **Git** (para clonar el repositorio)

### 2️⃣ Clonar el Repositorio

```bash
git clone https://github.com/AlvaroN-dev/RiwiShop.git
cd RiwiShop
git checkout HUS-3
```

### 3️⃣ Configurar la Base de Datos

#### Crear la base de datos:

```bash
# Conectar a MySQL
mysql -u root -p

# O ejecutar directamente el script
mysql -u root -p < src/main/resources/MiniTienda.sql
```

#### Script SQL (MiniTienda.sql):

```sql
CREATE DATABASE IF NOT EXISTS riwishop;
USE riwishop;

CREATE TABLE productos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT chk_precio_positivo CHECK (precio >= 0),
    CONSTRAINT chk_stock_positivo CHECK (stock >= 0)
);
```

### 4️⃣ Configurar application.properties

Editar `src/main/resources/application.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/riwishop?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.user=root
db.password=TU_PASSWORD_AQUI
db.driver=com.mysql.cj.jdbc.Driver
```

⚠️ **Importante**: Cambiar `TU_PASSWORD_AQUI` por tu contraseña de MySQL.

---

## ▶️ Ejecutar la Aplicación

### Opción 1: Usando Maven

```bash
# Compilar
mvn clean compile

# Ejecutar
mvn exec:java -Dexec.mainClass="com.minitienda.ui.MainApp"
```

### Opción 2: Usando Scripts Batch (Windows)

```bash
# Solo compilar
compilar.bat

# Solo ejecutar
ejecutar.bat

# Compilar y ejecutar
compilar-y-ejecutar.bat

# Crear JAR ejecutable
crear-jar.bat
```

### Opción 3: Ejecutar JAR

```bash
# Crear el JAR
mvn clean package

# Ejecutar el JAR
java -jar target/riwishop-jdbc-1.0.0.jar
```

---

## 📋 Funcionalidades del Menú

### Menú Principal

```
╔════════════════════════════════════════╗
║   SISTEMA DE INVENTARIO - RIWISHOP    ║
╠════════════════════════════════════════╣
║  1. Agregar producto                  ║
║  2. Listar inventario                 ║
║  3. Actualizar precio                 ║
║  4. Actualizar stock                  ║
║  5. Eliminar producto                 ║
║  6. Buscar producto por nombre        ║
║  7. Salir                             ║
╚════════════════════════════════════════╝
```

### 1. Agregar Producto

- Solicita: nombre, precio, stock
- Valida: 
  - Nombre no vacío (3-100 caracteres)
  - Precio > 0 y <= $999,999.99
  - Stock >= 0 y <= 99,999
  - Nombre no duplicado
- Muestra mensaje de éxito con datos del producto creado
- Incrementa contador de altas

### 2. Listar Inventario

- Muestra todos los productos ordenados por nombre
- Formato de tabla con ID, nombre, precio y stock
- Muestra total de productos
- Mensaje si el inventario está vacío

### 3. Actualizar Precio

- Solicita ID del producto
- Muestra información actual del producto
- Solicita nuevo precio
- Valida precio > 0
- Muestra comparación: precio anterior vs. nuevo
- Incrementa contador de actualizaciones

### 4. Actualizar Stock

- Solicita ID del producto
- Muestra información actual del producto
- Solicita nuevo stock
- Valida stock >= 0
- Muestra comparación: stock anterior vs. nuevo
- Incrementa contador de actualizaciones

### 5. Eliminar Producto

- Solicita ID del producto
- Muestra información del producto
- Solicita confirmación
- Elimina el producto si se confirma
- Incrementa contador de bajas

### 6. Buscar Producto por Nombre

- Solicita nombre o parte del nombre
- Búsqueda parcial (LIKE '%texto%')
- Muestra todos los productos que coinciden
- Mensaje si no hay coincidencias

### 7. Salir

- Muestra resumen de operaciones:
  - Total de productos agregados
  - Total de productos eliminados
  - Total de actualizaciones
- Mensaje de despedida
- Cierra la aplicación

---

## ⚠️ Manejo de Errores

### Excepciones Capturadas y Mensajes

| Situación | Excepción | Mensaje al Usuario |
|-----------|-----------|-------------------|
| Nombre vacío | DatoInvalidoException | "El nombre no puede estar vacío" |
| Precio negativo | DatoInvalidoException | "El precio no puede ser negativo" |
| Stock negativo | DatoInvalidoException | "El stock no puede ser negativo" |
| Nombre duplicado | DuplicadoException | "Ya existe un producto con ese nombre" |
| Error de BD | PersistenciaException | "Error de base de datos: [detalle]" |
| Formato inválido | NumberFormatException | "Debe ingresar un número válido" |
| Usuario cancela | - | "Operación cancelada" |

### Características del Manejo de Errores

✅ **Sin interrupciones**: Ningún error detiene la aplicación  
✅ **Mensajes claros**: Explicación simple del problema  
✅ **Vuelta al menú**: Siempre regresa al menú principal  
✅ **Excepciones personalizadas**: Errores específicos por capa  
✅ **Log de contexto**: Traza completa para debugging

## 🎯 Responsabilidades por Capa

| Clase/Interface | Responsabilidad Principal | ✅ Sí Debe | ❌ No Debe |
|-----------------|---------------------------|-----------|-----------|
| **MainApp** | Interacción con usuario | Mostrar menú, capturar datos, mostrar mensajes | Validar datos, ejecutar SQL, acceder a DAO |
| **InventarioServiceImpl** | Lógica de negocio | Validar datos, verificar duplicados, coordinar operaciones | Ejecutar SQL directo, mostrar mensajes al usuario |
| **ProductoDAOImpl** | Acceso a datos | Ejecutar SQL, mapear ResultSet, gestionar conexiones | Validar reglas de negocio, mostrar mensajes |
| **Producto** | Modelo de dominio | Almacenar datos, proporcionar getters/setters | Lógica de negocio, acceso a BD |
| **ConnectionFactory** | Gestión de conexiones | Crear conexiones, cargar configuración | Lógica de negocio, operaciones CRUD |
| **Excepciones** | Reportar errores | Encapsular información del error | Lógica de negocio |

---

### Detalle de Responsabilidades

#### 🎨 Capa de Presentación (MainApp)
```
✅ Mostrar menú con JOptionPane
✅ Capturar entrada del usuario
✅ Mostrar mensajes de éxito/error/información
✅ Capturar todas las excepciones
✅ Controlar flujo del menú
✅ Contar operaciones realizadas
✅ Mostrar resumen final
❌ NO validar reglas de negocio
❌ NO acceder directamente a DAO
❌ NO ejecutar SQL
```

#### � Capa de Negocio (InventarioServiceImpl)
```
✅ Validar datos según reglas de negocio
✅ Verificar duplicados
✅ Coordinar operaciones entre capas
✅ Lanzar DatoInvalidoException
✅ Lanzar DuplicadoException
✅ Propagar PersistenciaException
❌ NO ejecutar SQL directamente
❌ NO mostrar mensajes al usuario
❌ NO gestionar conexiones BD
```

#### 💾 Capa de Datos (ProductoDAOImpl)
```
✅ Ejecutar consultas SQL con PreparedStatement
✅ Mapear ResultSet a objetos Producto
✅ Gestionar try-with-resources
✅ Traducir SQLException a PersistenciaException
✅ Cerrar automáticamente recursos
❌ NO validar reglas de negocio
❌ NO mostrar mensajes al usuario
❌ NO manejar lógica de negocio
```

#### 📊 Capa de Dominio (Producto)
```
✅ Representar la entidad de negocio
✅ Almacenar datos (id, nombre, precio, stock)
✅ Proporcionar getters y setters
✅ Implementar toString()
❌ NO contener lógica de negocio
❌ NO acceder a base de datos
❌ NO validar datos
```

#### ⚙️ Configuración (ConnectionFactory)
```
✅ Cargar application.properties
✅ Crear conexiones JDBC
✅ Inicializar driver MySQL
✅ Proporcionar método getConnection()
❌ NO ejecutar operaciones CRUD
❌ NO contener lógica de negocio
```

## 📊 Flujo de Datos Completo

### Ejemplo: Agregar Producto

```
👤 USUARIO
    │ Ingresa: "Laptop Dell", 1500.00, 10
    ↓
🎨 MainApp.agregarProducto()
    │ JOptionPane.showInputDialog()
    ↓
💼 InventarioServiceImpl.agregarProducto()
    │ ├─ validarNombre("Laptop Dell")          ✅
    │ ├─ validarPrecio(1500.00)                ✅
    │ ├─ validarStock(10)                      ✅
    │ └─ productoDAO.existePorNombre()         ❌ No existe
    ↓
💾 ProductoDAOImpl.crear()
    │ try-with-resources
    │ PreparedStatement: INSERT INTO productos...
    │ stmt.setString(1, "Laptop Dell")
    │ stmt.setDouble(2, 1500.00)
    │ stmt.setInt(3, 10)
    ↓
🗄️ MySQL Database
    │ Ejecuta INSERT
    │ Genera ID auto_increment = 1
    ↓
💾 ProductoDAOImpl
    │ ResultSet generatedKeys
    │ producto.setId(1)
    │ return producto
    ↓
💼 InventarioServiceImpl
    │ return producto creado
    ↓
🎨 MainApp
    │ contadorAltas++
    │ mostrarExito("Producto agregado...")
    ↓
👤 USUARIO
    │ Ve mensaje: "Producto agregado exitosamente"
```

### Flujo de Excepciones

```
🗄️ SQLException en DAO
    ↓ catch
💾 ProductoDAOImpl
    ↓ throw new PersistenciaException("Error al...", e)
💼 InventarioServiceImpl
    ↓ propaga (throws PersistenciaException)
🎨 MainApp
    ↓ catch (PersistenciaException e)
👤 USUARIO
    │ Ve: "Error de base de datos: [mensaje]"
```

---

## 🔧 Comandos y Scripts

### Comandos Maven

```bash
# Limpiar y compilar
mvn clean compile

# Ejecutar aplicación
mvn exec:java -Dexec.mainClass="com.minitienda.ui.MainApp"

# Crear JAR ejecutable
mvn clean package

# Instalar dependencias
mvn dependency:resolve

# Verificar proyecto
mvn validate

# Ver árbol de dependencias
mvn dependency:tree
```

### Scripts Batch (Windows)

```bash
# Compilar proyecto
.\compilar.bat

# Ejecutar aplicación
.\ejecutar.bat

# Compilar y ejecutar en un solo comando
.\compilar-y-ejecutar.bat

# Crear JAR ejecutable
.\crear-jar.bat
```

### Comandos Git

```bash
# Clonar repositorio en rama HUS-3
git clone -b HUS-3 https://github.com/AlvaroN-dev/RiwiShop.git

# Ver rama actual
git branch

# Cambiar a rama HUS-3
git checkout HUS-3

# Ver estado
git status

# Ver commits
git log --oneline

# Ver estado
git status

# Commit
git add .
git commit -m "Implementación JDBC completa"
git push origin HUS-2
```

### Base de Datos
```bash
# Importar schema
mysql -u root -p < database/schema.sql

# Backup
mysqldump -u root -p riwishop > backup.sql

# Restaurar
mysql -u root -p riwishop < backup.sql

# Conectar a MySQL
mysql -u root -p riwishop
```

## 📝 Checklist de Implementación

### Fase 1: Configuración Inicial
- [x] Crear estructura de carpetas
- [x] Configurar pom.xml con dependencias
- [x] Crear db.properties
- [x] Crear script schema.sql
- [x] Ejecutar script en MySQL
- [x] Verificar conexión a BD

### Fase 2: Modelo e Interfaces
- [x] Crear clase Producto con atributos
- [x] Implementar constructores y getters/setters
- [x] Crear interface Repositorio<T>
- [x] Crear interface ServicioInventario
- [x] Documentar métodos con JavaDoc

### Fase 3: Capa de Datos
- [x] Implementar ConnectionFactory
- [x] Cargar properties desde archivo
- [x] Implementar ProductoRepositorio
- [x] Método crear() con INSERT
- [x] Método buscarPorId() con SELECT
- [x] Método buscarTodos() con SELECT
- [x] Método actualizar() con UPDATE
- [x] Método eliminar() con DELETE
- [x] Método buscarPorNombre() con LIKE
- [x] Usar try-with-resources
- [x] Mapear ResultSet a Producto

### Fase 4: Capa de Negocio
- [x] Implementar ServicioInventarioImpl
- [x] Validar nombre no vacío
- [x] Validar precio >= 0
- [x] Validar stock >= 0
- [x] Implementar todos los métodos de interface
- [x] Manejar excepciones apropiadamente

### Fase 5: Interfaz de Usuario
- [x] Crear MiTienda.java con main()
- [x] Implementar menú con JOptionPane
- [x] Opción 1: Agregar producto
- [x] Opción 2: Listar inventario
- [x] Opción 3: Actualizar precio
- [x] Opción 4: Actualizar stock
- [x] Opción 5: Eliminar producto
- [x] Opción 6: Buscar por nombre
- [x] Opción 7: Salir con resumen
- [x] Contadores de operaciones
- [x] Manejo de NumberFormatException
- [x] Manejo de SQLException con mensajes claros
- [x] Validación de entrada vacía

### Fase 6: Pruebas
- [x] Probar agregar producto normal
- [x] Probar agregar producto duplicado
- [x] Probar agregar con precio negativo
- [x] Probar listar inventario vacío
- [x] Probar listar inventario con datos
- [x] Probar actualizar precio existente
- [x] Probar actualizar precio inexistente
- [x] Probar actualizar stock
- [x] Probar eliminar con confirmación
- [x] Probar buscar con coincidencias
- [x] Probar buscar sin resultados
- [x] Verificar resumen final

### Fase 7: Documentación
- [x] Crear README completo
- [x] Documentar instalación
- [x] Documentar uso
- [x] Crear diagrama de arquitectura
- [x] Documentar casos de uso
- [x] Agregar solución de problemas

## 🎨 Diagrama de Clases UML

```
┌─────────────────────────────────────┐
│         <<interface>>               │
│        Repositorio<T>               │
├─────────────────────────────────────┤
│ + crear(T): void                    │
│ + buscarPorId(int): T               │
│ + buscarTodos(): List<T>            │
│ + actualizar(T): void               │
│ + eliminar(int): void               │
└──────────────┬──────────────────────┘
               │ implements
               │
┌──────────────▼──────────────────────┐
│      ProductoRepositorio            │
├─────────────────────────────────────┤
│ - (métodos CRUD con JDBC)           │
│ + buscarPorNombre(String): List     │
└─────────────────────────────────────┘


┌─────────────────────────────────────┐
│         <<interface>>               │
│      ServicioInventario             │
├─────────────────────────────────────┤
│ + agregarProducto(...)              │
│ + actualizarPrecio(...)             │
│ + actualizarStock(...)              │
│ + eliminarProducto(...)             │
│ + buscarPorNombre(...): List        │
│ + listarTodos(): List               │
└──────────────┬──────────────────────┘
               │ implements
               │
┌──────────────▼──────────────────────┐
│    ServicioInventarioImpl           │
├─────────────────────────────────────┤
│ - repositorio: ProductoRepositorio  │
├─────────────────────────────────────┤
│ + (implementa validaciones)         │
└─────────────────────────────────────┘


┌─────────────────────────────────────┐
│           Producto                  │
├─────────────────────────────────────┤
│ - id: int                           │
│ - nombre: String                    │
│ - precio: double                    │
│ - stock: int                        │
├─────────────────────────────────────┤
│ + getId(): int                      │
│ + setId(int): void                  │
│ + getNombre(): String               │
│ + setNombre(String): void           │
│ + getPrecio(): double               │
│ + setPrecio(double): void           │
│ + getStock(): int                   │
│ + setStock(int): void               │
│ + toString(): String                │
└─────────────────────────────────────┘


┌─────────────────────────────────────┐
│       ConnectionFactory             │
├─────────────────────────────────────┤
│ - props: Properties {static}        │
├─────────────────────────────────────┤
│ + getConnection(): Connection       │
│   {static}                          │
└─────────────────────────────────────┘


┌─────────────────────────────────────┐
│          MiTienda                   │
├─────────────────────────────────────┤
│ - servicio: ServicioInventario      │
│ - contadorAltas: int                │
│ - contadorBajas: int                │
│ - contadorActualizaciones: int      │
├─────────────────────────────────────┤
│ + main(String[]): void              │
│ - agregarProducto(): void           │
│ - listarInventario(): void          │
│ - actualizarPrecio(): void          │
│ - actualizarStock(): void           │
│ - eliminarProducto(): void          │
│ - buscarProducto(): void            │
│ - mostrarResumenFinal(): void       │
└─────────────────────────────────────┘
```

## 🔄 Diagrama de Secuencia (Agregar Producto)

```
Usuario  →  MiTienda  →  ServicioImpl  →  Repositorio  →  BD
   │           │              │               │            │
   │──(1)─────→│              │               │            │
   │  Opción 1 │              │               │            │
   │           │              │               │            │
   │←─(2)─────-│              │               │            │
   │  Pedir    │              │               │            │
   │  datos    │              │               │            │
   │           │              │               │            │
   │──(3)─────→│              │               │            │
   │  Nombre,  │              │               │            │
   │  precio,  │              │               │            │
   │  stock    │              │               │            │
   │           │              │               │            │
   │           │──(4)────────→│               │            │
   │           │ agregarProd  │               │            │
   │           │              │               │            │
   │           │              │──(5)─────────→│            │
   │           │              │ Validar datos │            │
   │           │              │               │            │
   │           │              │──(6)─────────→│            │
   │           │              │  crear(prod)  │            │
   │           │              │               │            │
   │           │              │               │──(7)──────→│
   │           │              │               │   INSERT   │
   │           │              │               │            │
   │           │              │               │←─(8)──────-│
   │           │              │               │    OK      │
   │           │              │               │            │
   │           │              │←─(9)─────────-│            │
   │           │              │     void      │            │
   │           │              │               │            │
   │           │←─(10)───────-│               │            │
   │           │    void      │               │            │
   │           │              │               │            │
   │←─(11)────-│              │               │            │
   │  Mensaje  │              │               │            │
   │  éxito    │              │               │            │
```

## 📋 Tabla de Responsabilidades

| Clase/Interface | Responsabilidad Principal | No Debe Hacer |
|-----------------|---------------------------|---------------|
| **Producto** | Almacenar datos del producto | Lógica de negocio, SQL |
| **Repositorio<T>** | Definir contrato CRUD | Implementación específica |
| **ServicioInventario** | Definir operaciones de negocio | Acceso directo a BD |
| **ProductoRepositorio** | Ejecutar SQL y mapear datos | Validaciones de negocio |
| **ServicioInventarioImpl** | Validar reglas de negocio | SQL directo |
| **ConnectionFactory** | Proveer conexiones JDBC | Lógica de negocio |
| **MiTienda** | Interactuar con usuario | Lógica de negocio, SQL |

## 🎓 Conceptos Java Aplicados

### 1. Interfaces
```java
// Contrato que define comportamiento
public interface Repositorio<T> {
    void crear(T entidad);
    // ...
}

// Múltiples implementaciones posibles
class ProductoRepositorio implements Repositorio<Producto> { }
class ProductoRepositorioMemoria implements Repositorio<Producto> { }
```

### 2. Genéricos
```java
// T es un tipo genérico
public interface Repositorio<T> {
    List<T> buscarTodos();
}

// Se especifica el tipo concreto al usar
Repositorio<Producto> repo = new ProductoRepositorio();
```

### 3. Try-with-resources (Java 7+)
```java
// AutoCloseable - cierre automático
try (Connection conn = getConnection();
     PreparedStatement stmt = conn.prepareStatement(sql)) {
    // Uso de recursos
} // Se cierran automáticamente aquí
```

### 4. PreparedStatement
```java
// ✅ Correcto - Previene SQL Injection
String sql = "SELECT * FROM productos WHERE id = ?";
stmt.setInt(1, id);

// ❌ Incorrecto - Vulnerable a SQL Injection
String sql = "SELECT * FROM productos WHERE id = " + id;
```

### 5. Exception Handling
```java
try {
    // Código que puede fallar
} catch (SQLException e) {
    // Manejo específico
    throw new RuntimeException("Error: " + e.getMessage(), e);
} catch (Exception e) {
    // Manejo genérico
}
```

### 6. Static Members
```java
public class ConnectionFactory {
    private static Properties props = new Properties();
    
    public static Connection getConnection() {
        // Método estático - no requiere instancia
    }
}
```

### 7. Factory Pattern
```java
// En lugar de: new Connection()
// Usamos: ConnectionFactory.getConnection()
// Ventaja: Centraliza y abstrae la creación
```

## 🔐 Seguridad Implementada

### ✅ Prevención SQL Injection
```java
// SEGURO con PreparedStatement
String sql = "SELECT * FROM productos WHERE nombre LIKE ?";
stmt.setString(1, "%" + busqueda + "%");

// INSEGURO - NO USAR
String sql = "SELECT * FROM productos WHERE nombre LIKE '%" + busqueda + "%'";
```

### ✅ Validación de Entrada
```java
if (nombre == null || nombre.trim().isEmpty()) {
    throw new IllegalArgumentException("Nombre requerido");
}
if (precio < 0) {
    throw new IllegalArgumentException("Precio inválido");
}
```

### ✅ Manejo de Credenciales
```properties
# db.properties - NO subir a Git público
db.user=root
db.password=mi_password_seguro

# .gitignore
*.properties
```

### ✅ Cierre de Recursos
```java
// try-with-resources garantiza cierre
// Previene connection leaks
try (Connection conn = getConnection()) {
    // uso
} // conn.close() automático
```

---

## 📊 Métricas del Proyecto

| Métrica | Valor | Detalle |
|---------|-------|---------|
| **Total de clases** | 10 | MainApp, Impl's, Producto, etc. |
| **Total de interfaces** | 2 | InventarioServiceLocal, ProductoDAO |
| **Excepciones personalizadas** | 3 | DatoInvalidoException, DuplicadoException, PersistenciaException |
| **Líneas de código** | 1,400+ | Incluyendo documentación JavaDoc |
| **Métodos públicos** | 30+ | Operaciones expuestas en interfaces |
| **Operaciones CRUD** | 7 | Crear, Leer (todos/uno/nombre), Actualizar, Eliminar, Existe |
| **Validaciones implementadas** | 12+ | Nombre, precio, stock, duplicados |
| **Capas de arquitectura** | 5 | UI, Service, DAO, Model, Exceptions |
| **Cobertura de excepciones** | 100% | Todas las excepciones manejadas |
| **Tablas en BD** | 1 | productos |
| **Campos de tabla** | 6 | id, nombre, precio, stock, fechas |
| **Story Points (HUS-3)** | 13 | Arquitectura por capas + Excepciones |

---

## 🎯 Cumplimiento de Requerimientos HUS-3

### ✅ Arquitectura por Capas

| Requisito | Estado | Evidencia |
|-----------|--------|-----------|
| Capa UI separada | ✅ | `com.minitienda.ui.MainApp` |
| Capa Service separada | ✅ | `com.minitienda.service.*` |
| Capa DAO separada | ✅ | `com.minitienda.dao.*` |
| Capa Model separada | ✅ | `com.minitienda.modelo.Producto` |
| UI no accede a DAO | ✅ | Solo usa `InventarioServiceLocal` |
| Service no ejecuta SQL | ✅ | Usa `ProductoDAO` |
| DAO no valida negocio | ✅ | Solo SQL y mapeo |

### ✅ Excepciones Personalizadas

| Excepción | Propósito | Lanzada por | Estado |
|-----------|-----------|-------------|--------|
| `DatoInvalidoException` | Validación de datos | Service | ✅ |
| `DuplicadoException` | Nombres duplicados | Service | ✅ |
| `PersistenciaException` | Errores de BD | DAO | ✅ |

### ✅ Validaciones y Control de Errores

- [x] Nombre: no vacío, 3-100 caracteres
- [x] Precio: > 0, <= $999,999.99
- [x] Stock: >= 0, <= 99,999
- [x] Verificación de duplicados
- [x] Try-with-resources en todos los métodos DAO
- [x] PreparedStatement (seguridad SQL)
- [x] Errores no interrumpen el programa
- [x] Mensajes claros y amigables
- [x] Contadores de operaciones
- [x] Resumen final al salir

### ✅ Funcionalidad CRUD Completa

- [x] 1. Agregar producto (INSERT)
- [x] 2. Listar inventario (SELECT ALL)
- [x] 3. Actualizar precio (UPDATE)
- [x] 4. Actualizar stock (UPDATE)
- [x] 5. Eliminar producto (DELETE)
- [x] 6. Buscar por nombre (SELECT LIKE)
- [x] 7. Salir con resumen

### ✅ Documentación

- [x] JavaDoc en clases y métodos
- [x] Comentarios explicativos
- [x] README.md completo
- [x] ARQUITECTURA.md
- [x] FLUJO_EJECUCION.md
- [x] PRUEBAS.md
- [x] VERIFICACION_COMPLETA.md

---

## 📚 Documentación Adicional

Este proyecto incluye documentación extensa en archivos separados:

| Documento | Contenido |
|-----------|-----------|
| **ARQUITECTURA.md** | Explicación detallada de cada capa, diagramas, patrones |
| **FLUJO_EJECUCION.md** | Flujo completo de cada operación con excepciones |
| **PRUEBAS.md** | Plan de pruebas por capa y casos de uso |
| **VERIFICACION_COMPLETA.md** | Checklist completo de todos los requisitos |
| **MiniTienda.sql** | Script completo de base de datos con ejemplos |

---

## 🏆 Conclusión

El proyecto **RiwiShop HUS-3** implementa exitosamente:

✅ **Arquitectura por Capas Completa**
- Separación clara: UI → Service → DAO → BD
- Bajo acoplamiento entre capas
- Alta cohesión dentro de cada capa

✅ **Excepciones Personalizadas**
- DatoInvalidoException para validaciones
- DuplicadoException para duplicados
- PersistenciaException para errores de BD
- Propagación controlada entre capas

✅ **Validaciones Robustas**
- En capa de negocio (Service)
- Mensajes claros y descriptivos
- Sin interrupciones del programa

✅ **Seguridad y Buenas Prácticas**
- PreparedStatement (previene SQL Injection)
- Try-with-resources (gestión automática)
- Cierre correcto de recursos
- Manejo completo de excepciones

✅ **Interfaz de Usuario Intuitiva**
- Menú claro con JOptionPane
- Mensajes amigables
- Confirmaciones en operaciones críticas
- Resumen de operaciones al salir

✅ **Código Limpio y Documentado**
- JavaDoc completo
- Comentarios explicativos
- Nombres descriptivos
- Estructura organizada

---

## 👨‍💻 Autor y Licencia

**Proyecto**: RiwiShop - Sistema de Inventario  
**Autor**: AlvaroN-dev  
**Repositorio**: [https://github.com/AlvaroN-dev/RiwiShop](https://github.com/AlvaroN-dev/RiwiShop)  
**Rama**: HUS-3 (Arquitectura por Capas)  
**Licencia**: Uso Educativo  
**Tecnologías**: Java 17, MySQL 8.0, JDBC, Maven, JOptionPane

---

## 📞 Soporte y Contacto

Si encuentras algún problema o tienes sugerencias:

1. **Issues**: Abre un issue en GitHub
2. **Pull Requests**: Son bienvenidos
3. **Documentación**: Consulta los archivos *.md incluidos
4. **Logs**: Revisa la salida de consola para errores detallados

---

## 🔄 Versiones

- **v1.0.0-HUS-2**: Implementación básica con JDBC
- **v2.0.0-HUS-3**: Arquitectura por capas + Excepciones personalizadas ✨ *Actual*

---

**¡Gracias por usar RiwiShop!** 🎉

## 🏆 Conclusión

El proyecto **RiwiShop JDBC** implementa exitosamente:

✅ **Arquitectura en capas** bien definida  
✅ **Interfaces** para desacoplamiento  
✅ **JDBC básico** con PreparedStatement  
✅ **Validaciones robustas** en todas las capas  
✅ **Manejo de excepciones** apropiado  
✅ **Try-with-resources** para gestión de recursos  
✅ **JOptionPane** para interfaz de usuario  
✅ **Base de datos relacional** con constraints  
