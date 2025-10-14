# 📁 Estructura Completa del Proyecto RiwiShop JDBC

## 🌳 Árbol de Directorios

```
RiwiShop/
│
├── 📄 pom.xml                          # Configuración Maven
├── 📄 README.md                        # Documentación principal
├── 📄 .gitignore                       # Archivos ignorados por Git
│
├── 📂 src/
│   ├── 📂 main/
│   │   ├── 📂 java/
│   │   │   └── 📂 com/
│   │   │       └── 📂 codeup/
│   │   │           └── 📂 mitienda/
│   │   │               │
│   │   │               ├── 📄 MiTienda.java
│   │   │               │   └── Clase principal con menú JOptionPane
│   │   │               │
│   │   │               ├── 📂 modelo/
│   │   │               │   └── 📄 Producto.java
│   │   │               │       └── Clase de dominio (id, nombre, precio, stock)
│   │   │               │
│   │   │               ├── 📂 interfaces/
│   │   │               │   ├── 📄 Repositorio.java
│   │   │               │   │   └── Interface genérica CRUD<T>
│   │   │               │   └── 📄 ServicioInventario.java
│   │   │               │       └── Interface de servicios de negocio
│   │   │               │
│   │   │               ├── 📂 repositorio/
│   │   │               │   └── 📄 ProductoRepositorio.java
│   │   │               │       └── Implementación JDBC del repositorio
│   │   │               │
│   │   │               ├── 📂 servicio/
│   │   │               │   └── 📄 ServicioInventarioImpl.java
│   │   │               │       └── Lógica de negocio e implementación
│   │   │               │
│   │   │               └── 📂 config/
│   │   │                   └── 📄 ConnectionFactory.java
│   │   │                       └── Factory para conexiones JDBC
│   │   │
│   │   └── 📂 resources/
│   │       └── 📄 db.properties
│   │           └── Configuración de base de datos
│   │
│   └── 📂 test/
│       └── 📂 java/
│           └── 📂 com/
│               └── 📂 codeup/
│                   └── 📂 mitienda/
│                       └── 📄 (Tests unitarios - opcional)
│
├── 📂 database/
│   ├── 📄 schema.sql                   # Script de creación de BD
│   ├── 📄 datos_prueba.sql             # Datos de prueba adicionales
│   └── 📄 consultas_utiles.sql         # Queries de verificación
│
├── 📂 lib/                             # Librerías externas (si no usas Maven)
│   └── 📄 mysql-connector-j-8.2.0.jar
│
├── 📂 docs/
│   ├── 📄 HISTORIA_USUARIO.md          # Documento HU original
│   ├── 📄 DIAGRAMAS.md                 # Diagramas UML
│   └── 📄 MANUAL_USUARIO.pdf           # Manual de usuario
│
└── 📂 target/                          # Generado por Maven (ignorar en Git)
    ├── 📂 classes/
    ├── 📂 generated-sources/
    └── 📄 riwishop-jdbc-1.0.0.jar
```

## 📦 Contenido de Cada Archivo

### 🔹 Archivos de Configuración

#### `pom.xml`
```xml
- Configuración Maven
- Dependencias: MySQL Connector
- Plugins: compiler, jar, shade
- Información del proyecto
```

#### `db.properties`
```properties
- URL de conexión JDBC
- Usuario y contraseña
- Driver de base de datos
```

#### `.gitignore`
```
target/
*.class
*.jar
*.properties  # Para no subir contraseñas
.idea/
.vscode/
*.iml
```

### 🔹 Código Java (src/main/java)

#### 1. `MiTienda.java` (Principal)
```java
- main() método
- Menú con JOptionPane
- Switch-case para opciones
- Contadores de operaciones
- Manejo de excepciones global
```

#### 2. `modelo/Producto.java`
```java
- Atributos: id, nombre, precio, stock
- Constructores (vacío, parcial, completo)
- Getters y Setters
- toString() formateado
```

#### 3. `interfaces/Repositorio.java`
```java
- crear(T entidad)
- buscarPorId(int id)
- buscarTodos()
- actualizar(T entidad)
- eliminar(int id)
```

#### 4. `interfaces/ServicioInventario.java`
```java
- agregarProducto(nombre, precio, stock)
- actualizarPrecio(id, precio)
- actualizarStock(id, stock)
- eliminarProducto(id)
- buscarPorNombre(nombre)
- listarTodos()
```

#### 5. `repositorio/ProductoRepositorio.java`
```java
- Implementa Repositorio<Producto>
- Métodos con PreparedStatement
- Mapeo ResultSet → Producto
- Try-with-resources
- Manejo SQLException
```

#### 6. `servicio/ServicioInventarioImpl.java`
```java
- Implementa ServicioInventario
- Validaciones de negocio
- Usa ProductoRepositorio
- Lanza IllegalArgumentException
```

#### 7. `config/ConnectionFactory.java`
```java
- Carga db.properties
- getConnection() estático
- DriverManager.getConnection()
- Singleton pattern (implícito)
```

### 🔹 Scripts SQL (database/)

#### `schema.sql`
```sql
-- Creación de base de datos
-- Tabla productos con constraints
-- Índices
-- Datos iniciales de prueba
-- Consultas de verificación
```

#### `datos_prueba.sql` (Adicional)
```sql
-- 50 productos variados
-- Diferentes categorías
-- Rangos de precios diversos
```

#### `consultas_utiles.sql` (Adicional)
```sql
-- Ver stock bajo
-- Productos por rango de precio
-- Estadísticas básicas
-- Verificar integridad
```

## 🎯 Responsabilidades por Capa

### Capa de Presentación (Vista)
```
📄 MiTienda.java
├── Muestra menú JOptionPane
├── Captura entrada del usuario
├── Muestra mensajes y resultados
└── Maneja flujo de navegación
```

### Capa de Servicio (Lógica de Negocio)
```
📄 ServicioInventarioImpl.java
├── Valida reglas de negocio
├── Coordina operaciones complejas
├── Lanza excepciones de validación
└── Transforma datos si necesario
```

### Capa de Repositorio (Acceso a Datos)
```
📄 ProductoRepositorio.java
├── Ejecuta SQL con JDBC
├── Mapea ResultSet a objetos
├── Maneja conexiones BD
└── Lanza RuntimeException en error SQL
```

### Capa de Modelo (Dominio)
```
📄 Producto.java
├── Representa entidad de negocio
├── Almacena datos sin lógica
├── Getters/Setters simples
└── Validación básica en setters (opcional)
```

### Capa de Configuración
```
📄 ConnectionFactory.java
├── Gestiona configuración JDBC
├── Crea conexiones a BD
├── Carga properties
└── Inicializa driver
```

## 📊 Flujo de Datos

```
Usuario → JOptionPane (MiTienda.java)
            ↓
    ServicioInventarioImpl
            ↓ validaciones
    ProductoRepositorio
            ↓ SQL
    Base de Datos MySQL
            ↓ ResultSet
    ProductoRepositorio
            ↓ mapeo
    ServicioInventarioImpl
            ↓
    MiTienda.java → JOptionPane
            ↓
         Usuario
```

## 🔧 Comandos Útiles

### Maven
```bash
# Limpiar y compilar
mvn clean compile

# Ejecutar
mvn exec:java -Dexec.mainClass="com.codeup.mitienda.MiTienda"

# Empaquetar
mvn clean package

# Instalar dependencias
mvn dependency:resolve
```

### Git
```bash
# Clonar rama específica
git clone -b HUS-2 https://github.com/AlvaroN-dev/RiwiShop.git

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

## 📊 Métricas del Proyecto

| Métrica | Valor |
|---------|-------|
| Total de clases | 7 |
| Total de interfaces | 2 |
| Líneas de código (aprox.) | 800+ |
| Métodos públicos | 25+ |
| Operaciones CRUD | 6 |
| Validaciones implementadas | 8+ |
| Tablas en BD | 1 |
| Campos de tabla | 6 |
| Story Points | 20 |

## 🎯 Cumplimiento de Requerimientos

### ✅ TASK 1: Modelo e Interfaces
- [x] Clase Producto { id, nombre, precio, stock }
- [x] Interface Repositorio<T> con 5 métodos CRUD
- [x] Interface ServicioInventario con 6 operaciones
- [x] ConnectionFactory con DriverManager
- [x] db.properties (url, user, password, driver)
- [x] Esquema BD: productos(id PK AI, nombre UNIQUE, precio DECIMAL, stock INT)

### ✅ TASK 2: Menú con JOptionPane
- [x] 1. Agregar producto
- [x] 2. Listar inventario
- [x] 3. Actualizar precio
- [x] 4. Actualizar stock
- [x] 5. Eliminar producto
- [x] 6. Buscar producto por nombre
- [x] 7. Salir con resumen (altas, bajas, actualizaciones)

### ✅ TASK 3: Flujo CRUD con JDBC
- [x] Agregar: INSERT INTO productos(nombre, precio, stock) VALUES (?,?,?)
- [x] Listar: SELECT id, nombre, precio, stock FROM productos
- [x] Actualizar precio: UPDATE productos SET precio=? WHERE id=?
- [x] Actualizar stock: UPDATE productos SET stock=? WHERE id=?
- [x] Eliminar: DELETE FROM productos WHERE id=?
- [x] Buscar: SELECT ... WHERE nombre LIKE ? (con %texto%)
- [x] Salir: Mostrar conteo de operaciones

### ✅ TASK 4: Validaciones y Mensajes
- [x] Manejo de NumberFormatException
- [x] Validación de entradas vacías
- [x] Validación de duplicados (error UNIQUE)
- [x] Manejo de SQLException con mensajes claros
- [x] Try-with-resources para Connection, PreparedStatement, ResultSet
- [x] showMessageDialog para errores y confirmaciones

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
