# SistemaInventario

Sistema de Gestión de Pedidos, Ventas e Inventario para una empresa comercial, desarrollado en **Java 17** con **JDBC**, **MySQL** y arquitectura **MVC + DAO**.

Aplicación de consola (modo texto) lista para abrir en **IntelliJ IDEA** o **NetBeans** y subir directamente a **GitHub**.

---

## Tecnologías

| Capa         | Tecnología |
|--------------|------------|
| Lenguaje     | Java JDK 17 |
| Build        | Apache Maven |
| Persistencia | JDBC (`PreparedStatement` + `ResultSet`) |
| Base de datos| MySQL 8.x |
| Arquitectura | MVC + DAO + Interfaces |
| Controles de versiones | Git / GitHub |

---

## Arquitectura

El proyecto sigue el patrón **MVC** combinado con el patrón **DAO** y el principio de inversión de dependencias (DIP).

```
src/main/java
├── conexion/        → ConexionBD (acceso JDBC a MySQL)
├── dao/             → ProductoDAO (implementación JDBC)
├── interfaces/      → ProductoRepository (contrato del repositorio)
├── modelo/          → Producto (entidad de dominio)
├── principal/       → Main (controlador / orquestador)
└── util/            → Menu (vista consola) y ScannerUtil (entradas)
```

| Capa       | Paquete     | Responsabilidad |
|------------|-------------|-----------------|
| Modelo     | `modelo`    | Entidades de dominio y reglas básicas. |
| Vista      | `util`      | Presentación en consola, banner, colores, tablas. |
| Controlador| `principal` | Orquesta el flujo y la interacción con el usuario. |
| Persistencia | `dao`     | Operaciones CRUD contra MySQL usando JDBC. |
| Conexión   | `conexion`  | Creación y cierre de conexiones JDBC. |
| Contratos  | `interfaces`| Abstracciones (ISP, DIP). |

---

## Requisitos previos

1. **Java JDK 17** instalado y `JAVA_HOME` configurado.
2. **Apache Maven 3.8+** instalado.
3. **MySQL 8.x** instalado y corriendo en el puerto `3306`.
4. **Git** instalado.
5. (Opcional) **IntelliJ IDEA** o **NetBeans**.

---

## 1. Configurar MySQL

### 1.1 Crear la base de datos

Abrir una consola de MySQL o usar un cliente gráfico (Workbench, DBeaver, HeidiSQL) y ejecutar:

```bash
mysql -u root -p < database/inventario.sql
```

Esto:

- Crea la base de datos `inventario`.
- Crea la tabla `producto` con `id_producto`, `nombre`, `descripcion`, `precio` y `stock`.
- Inserta 10 productos de prueba.

### 1.2 Verificar

```sql
USE inventario;
SELECT * FROM producto;
```

---

## 2. Configurar usuario y contraseña

La configuración de la conexión JDBC está centralizada en la clase:

```
src/main/java/conexion/ConexionBD.java
```

Modificar las constantes:

```java
private static final String HOST     = "localhost";
private static final int    PUERTO   = 3306;
private static final String BASE     = "inventario";
private static final String USUARIO  = "root";
private static final String PASSWORD = "";
```

> **Nota de seguridad:** en un proyecto real nunca se debe dejar la contraseña en el código fuente. Se recomienda moverla a una variable de entorno o archivo externo. Para fines académicos del SENA, se mantiene como constante modificable.

---

## 3. Importar el proyecto

### 3.1 IntelliJ IDEA

1. `File → Open →` seleccionar la carpeta `SistemaInventario`.
2. IntelliJ detectará automáticamente el `pom.xml`.
3. Esperar a que Maven descargue la dependencia `mysql-connector-j`.
4. Click derecho sobre `src/main/java/principal/Main.java` → `Run 'Main.main()'`.

### 3.2 NetBeans

1. `File → Open Project →` seleccionar la carpeta `SistemaInventario`.
2. NetBeans detectará el proyecto Maven.
3. Click derecho sobre el proyecto → `Run`.

---

## 4. Compilar y ejecutar por línea de comandos

```bash
# Compilar
mvn clean compile

# Ejecutar
mvn exec:java

# Empaquetar JAR
mvn clean package
java -jar target/SistemaInventario.jar
```

---

## 5. Funcionalidades del sistema

Al ejecutar, se muestra un menú interactivo con colores ANSI:

```
================ MENU ================
  1. Registrar producto
  2. Listar productos
  3. Buscar producto por ID
  4. Buscar producto por nombre
  5. Actualizar producto
  6. Eliminar producto
  7. Listar productos ordenados
  0. Salir
======================================
```

| Opción | Acción |
|--------|--------|
| 1 | Inserta un producto nuevo en MySQL. |
| 2 | Lista todos los productos en una tabla formateada. |
| 3 | Busca un producto por su `id_producto`. |
| 4 | Búsqueda parcial por nombre (LIKE, sin importar mayúsculas). |
| 5 | Modifica todos los campos de un producto existente. |
| 6 | Elimina un producto, pidiendo confirmación. |
| 7 | Ordena por nombre, precio o stock (ascendente / descendente). |
| 0 | Sale del sistema (con confirmación). |

---

## 6. Validaciones implementadas

- Nombre y descripción no pueden estar vacíos.
- Precio no puede ser negativo.
- Stock no puede ser negativo.
- ID inexistente → mensaje amigable.
- Captura de excepciones SQL con mensajes claros al usuario.
- Confirmación obligatoria antes de eliminar un producto.

---

## 7. Estándares de codificación

- **Clases** en `PascalCase`.
- **Variables y métodos** en `camelCase`.
- **Paquetes** en minúsculas.
- **JavaDoc** en todas las clases y métodos públicos.
- **Principios SOLID** aplicados (SRP, ISP, DIP).
- **try-with-resources** en JDBC para cerrar `Connection`, `PreparedStatement` y `ResultSet`.
- **PreparedStatement** en todas las consultas (prevención de inyección SQL).
- **Sin TODOs**, sin métodos vacíos, sin imports innecesarios.

---

## 8. Inicializar Git y subir a GitHub

```bash
# Dentro de la carpeta SistemaInventario
git init
git add .
git commit -m "feat: sistema de inventario completo con JDBC y MySQL"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/SistemaInventario.git
git push -u origin main
```

El proyecto ya incluye `.gitignore` configurado para ignorar:

- `target/`, `build/`, `bin/`, `out/`
- Archivos de IntelliJ (`.idea/`, `*.iml`)
- Archivos de NetBeans (`nbproject/`)
- Archivos de Eclipse (`.classpath`, `.project`)
- Archivos del sistema (`Thumbs.db`, `.DS_Store`)
- Logs y archivos temporales

---

## 9. Estructura completa del proyecto

```
SistemaInventario/
├── README.md
├── .gitignore
├── pom.xml
├── database/
│   └── inventario.sql
└── src/main/java/
    ├── conexion/
    │   └── ConexionBD.java
    ├── dao/
    │   └── ProductoDAO.java
    ├── interfaces/
    │   └── ProductoRepository.java
    ├── modelo/
    │   └── Producto.java
    ├── principal/
    │   └── Main.java
    └── util/
        ├── Menu.java
        └── ScannerUtil.java
```

---

## 10. Autor

Proyecto académico desarrollado para el SENA — formación en Java Full Stack.

**Stack:** Java 17 · Maven · JDBC · MySQL · MVC · DAO
