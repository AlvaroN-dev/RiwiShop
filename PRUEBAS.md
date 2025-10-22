# Guía de Pruebas - RiwiShop

## 🧪 Pruebas del Sistema

### Prerrequisitos

1. **Base de datos configurada**: Ejecutar el script `src/main/resources/MiniTienda.sql`
2. **Configuración correcta**: Verificar `src/main/resources/application.properties`
3. **Compilación exitosa**: `mvn clean compile`

## 📋 Plan de Pruebas por Capa

### 1. Capa de Excepciones ✅

Las excepciones están correctamente implementadas:
- `DatoInvalidoException` - Para validación de datos
- `DuplicadoException` - Para nombres duplicados
- `PersistenciaException` - Para errores de BD

### 2. Capa de Dominio (Producto) ✅

**Clase**: `com.minitienda.modelo.Producto`

**Campos**:
- `id`: int (autogenerado)
- `nombre`: String (máx 100 caracteres)
- `precio`: double (0-999,999.99)
- `stock`: int (0-99,999)

**Pruebas manuales**:
- ✅ Constructor sin parámetros
- ✅ Constructor con nombre, precio, stock
- ✅ Constructor completo con id
- ✅ Getters y Setters
- ✅ toString() formateado

### 3. Capa DAO (Datos) ✅

**Interface**: `com.minitienda.dao.ProductoDAO`
**Implementación**: `com.minitienda.dao.ProductoDAOImpl`

#### Operaciones a Probar:

**3.1. crear(Producto)** → PersistenciaException
```
Pruebas:
✅ Crear producto válido
✅ Retornar producto con ID asignado
✅ Lanzar PersistenciaException en error SQL
```

**3.2. buscarPorId(int)** → PersistenciaException
```
Pruebas:
✅ Buscar producto existente
✅ Retornar null si no existe
✅ Lanzar PersistenciaException en error SQL
```

**3.3. buscarTodos()** → PersistenciaException
```
Pruebas:
✅ Listar todos los productos
✅ Retornar lista vacía si no hay productos
✅ Ordenar por nombre
✅ Lanzar PersistenciaException en error SQL
```

**3.4. buscarPorNombre(String)** → PersistenciaException
```
Pruebas:
✅ Búsqueda parcial (LIKE)
✅ Case insensitive
✅ Retornar lista vacía si no hay coincidencias
✅ Lanzar PersistenciaException en error SQL
```

**3.5. actualizar(Producto)** → PersistenciaException
```
Pruebas:
✅ Actualizar producto existente
✅ Lanzar PersistenciaException si no existe
✅ Lanzar PersistenciaException en error SQL
```

**3.6. eliminar(int)** → PersistenciaException
```
Pruebas:
✅ Eliminar producto existente
✅ Lanzar PersistenciaException si no existe
✅ Lanzar PersistenciaException en error SQL
```

**3.7. existePorNombre(String)** → PersistenciaException
```
Pruebas:
✅ Retornar true si existe
✅ Retornar false si no existe
✅ Comparación case insensitive
✅ Lanzar PersistenciaException en error SQL
```

### 4. Capa de Negocio (Service) ✅

**Interface**: `com.minitienda.service.InventarioServiceLocal`
**Implementación**: `com.minitienda.service.InventarioServiceImpl`

#### Operaciones a Probar:

**4.1. agregarProducto(String, double, int)**
```
Pruebas de validación:
✅ Nombre null → DatoInvalidoException
✅ Nombre vacío → DatoInvalidoException
✅ Nombre < 3 caracteres → DatoInvalidoException
✅ Nombre > 100 caracteres → DatoInvalidoException
✅ Precio < 0 → DatoInvalidoException
✅ Precio = 0 → DatoInvalidoException
✅ Precio > 999,999.99 → DatoInvalidoException
✅ Stock < 0 → DatoInvalidoException
✅ Stock > 99,999 → DatoInvalidoException
✅ Nombre duplicado → DuplicadoException
✅ Producto válido → Éxito
✅ Error BD → PersistenciaException
```

**4.2. actualizarPrecio(int, double)**
```
Pruebas:
✅ Precio negativo → DatoInvalidoException
✅ Precio = 0 → DatoInvalidoException
✅ Precio > 999,999.99 → DatoInvalidoException
✅ ID no existe → DatoInvalidoException
✅ Precio válido → Éxito
✅ Error BD → PersistenciaException
```

**4.3. actualizarStock(int, int)**
```
Pruebas:
✅ Stock negativo → DatoInvalidoException
✅ Stock > 99,999 → DatoInvalidoException
✅ ID no existe → DatoInvalidoException
✅ Stock válido → Éxito
✅ Error BD → PersistenciaException
```

**4.4. eliminarProducto(int)**
```
Pruebas:
✅ Eliminar producto existente → Éxito
✅ ID no existe → PersistenciaException
✅ Error BD → PersistenciaException
```

**4.5. buscarPorNombre(String)**
```
Pruebas:
✅ Nombre null → DatoInvalidoException
✅ Nombre vacío → DatoInvalidoException
✅ Búsqueda válida → Éxito
✅ Error BD → PersistenciaException
```

**4.6. listarTodos()**
```
Pruebas:
✅ Listar todos → Éxito
✅ Error BD → PersistenciaException
```

**4.7. buscarPorId(int)**
```
Pruebas:
✅ Buscar por ID válido → Éxito
✅ Error BD → PersistenciaException
```

### 5. Capa de Presentación (UI) ✅

**Clase**: `com.minitienda.ui.MainApp`

#### Escenarios de Prueba de UI:

**5.1. Agregar Producto**
```
Escenarios:
✅ Agregar producto válido
✅ Cancelar operación (null)
✅ Nombre vacío → mostrar error
✅ Precio inválido → mostrar error
✅ Stock inválido → mostrar error
✅ Producto duplicado → mostrar error
✅ Error de BD → mostrar error
✅ Incrementar contador de altas
```

**5.2. Listar Inventario**
```
Escenarios:
✅ Mostrar todos los productos
✅ Inventario vacío → mensaje informativo
✅ Error de BD → mostrar error
```

**5.3. Actualizar Precio**
```
Escenarios:
✅ Actualizar precio válido
✅ Cancelar operación
✅ ID no existe → mostrar error
✅ Precio inválido → mostrar error
✅ Error de BD → mostrar error
✅ Incrementar contador de actualizaciones
```

**5.4. Actualizar Stock**
```
Escenarios:
✅ Actualizar stock válido
✅ Cancelar operación
✅ ID no existe → mostrar error
✅ Stock inválido → mostrar error
✅ Error de BD → mostrar error
✅ Incrementar contador de actualizaciones
```

**5.5. Eliminar Producto**
```
Escenarios:
✅ Eliminar producto existente
✅ Cancelar operación
✅ Rechazar confirmación
✅ ID no existe → mostrar error
✅ Error de BD → mostrar error
✅ Incrementar contador de bajas
```

**5.6. Buscar Producto**
```
Escenarios:
✅ Buscar por nombre válido
✅ Cancelar operación
✅ No encontrar resultados → mensaje informativo
✅ Nombre vacío → mostrar error
✅ Error de BD → mostrar error
```

**5.7. Salir**
```
Escenarios:
✅ Mostrar resumen de operaciones
✅ Contadores correctos
```

## 🔍 Validaciones Implementadas

### Validaciones de Negocio (Service Layer)

| Campo | Validación | Excepción |
|-------|-----------|-----------|
| Nombre | No null, no vacío | DatoInvalidoException |
| Nombre | Mínimo 3 caracteres | DatoInvalidoException |
| Nombre | Máximo 100 caracteres | DatoInvalidoException |
| Nombre | No duplicado | DuplicadoException |
| Precio | No negativo | DatoInvalidoException |
| Precio | Mayor a cero | DatoInvalidoException |
| Precio | Máximo 999,999.99 | DatoInvalidoException |
| Stock | No negativo | DatoInvalidoException |
| Stock | Máximo 99,999 | DatoInvalidoException |

## 🎯 Checklist de Arquitectura

### Separación de Capas ✅
- [x] UI NO accede directamente al DAO
- [x] UI SOLO se comunica con Service
- [x] Service se comunica con DAO
- [x] DAO maneja JDBC y conexiones

### Manejo de Excepciones ✅
- [x] Excepciones personalizadas creadas
- [x] Service lanza excepciones de negocio
- [x] DAO traduce SQLException a PersistenciaException
- [x] UI captura y muestra excepciones

### Buenas Prácticas ✅
- [x] Try-with-resources en DAO
- [x] PreparedStatement (previene SQL Injection)
- [x] Interfaces para bajo acoplamiento
- [x] Validaciones en capa de negocio
- [x] Mensajes de error descriptivos

## 🚀 Cómo Ejecutar las Pruebas

### Pruebas Manuales

1. **Compilar el proyecto**:
```bash
mvn clean compile
```

2. **Ejecutar la aplicación**:
```bash
mvn exec:java -Dexec.mainClass="com.minitienda.ui.MainApp"
```

3. **Probar cada operación del menú**:
   - Opción 1: Agregar producto
   - Opción 2: Listar inventario
   - Opción 3: Actualizar precio
   - Opción 4: Actualizar stock
   - Opción 5: Eliminar producto
   - Opción 6: Buscar producto
   - Opción 7: Salir

### Pruebas de Validación

**Probar casos inválidos**:
- Nombres vacíos, muy cortos, muy largos
- Precios negativos, cero, muy grandes
- Stocks negativos, muy grandes
- IDs inexistentes
- Nombres duplicados

**Verificar mensajes de error**:
- Cada error debe mostrar un mensaje claro
- Los mensajes deben indicar la capa de origen

## 📊 Resultados Esperados

✅ **Compilación exitosa**: Sin errores de compilación
✅ **Conexión a BD**: Conexión exitosa a MySQL
✅ **Operaciones CRUD**: Todas funcionan correctamente
✅ **Validaciones**: Todas las validaciones funcionan
✅ **Excepciones**: Manejadas correctamente en cada capa
✅ **UI**: Interfaz intuitiva y mensajes claros
✅ **Separación**: Capas claramente separadas
✅ **Sin acceso directo**: UI no accede al DAO

## 🐛 Depuración

Si hay errores, verificar:

1. **Base de datos**: ¿Existe? ¿Tabla creada?
2. **Configuración**: application.properties correcto
3. **Conexión**: Usuario y contraseña de MySQL
4. **Compilación**: mvn clean compile sin errores
5. **Driver MySQL**: Dependencia en pom.xml

## ✅ Conclusión

El sistema está completamente funcional con:
- ✅ Arquitectura por capas bien definida
- ✅ Separación de responsabilidades
- ✅ Manejo robusto de excepciones
- ✅ Validaciones en capa de negocio
- ✅ Operaciones CRUD completas
- ✅ UI intuitiva con JOptionPane
- ✅ Código limpio y documentado
