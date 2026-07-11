# CRUD de Productos — Java Swing + PostgreSQL

Aplicación de escritorio en Java Swing con:
- Login con autenticación contra PostgreSQL (contraseña cifrada con **BCrypt**).
- CRUD completo de productos (crear, listar, actualizar, eliminar, buscar).
- Datos visualizados en una **JTable**.
- Credenciales de la base de datos gestionadas mediante un archivo **.env** (nunca en el código fuente).

---

## 1. Requisitos previos

- JDK 17 o superior
- Maven 3.8+
- PostgreSQL 13+ instalado y en ejecución

---

## 2. Configuración de la base de datos

1. Crea la base de datos:
   ```sql
   CREATE DATABASE crud_productos_db;
   ```
2. Ejecuta el script `sql/schema.sql` sobre esa base de datos (crea las tablas `usuarios` y `productos`).
   ```bash
   psql -U postgres -d crud_productos_db -f sql/schema.sql
   ```

---

## 3. Configuración de credenciales (.env)

1. Copia el archivo de ejemplo:
   ```bash
   cp .env.example .env
   ```
2. Edita `.env` con tus datos reales:
   ```
   DB_HOST=localhost
   DB_PORT=5432
   DB_NAME=crud_productos_db
   DB_USER=postgres
   DB_PASSWORD=tu_password_real
   ```

El archivo `.env` está incluido en `.gitignore`, por lo que **nunca se sube al repositorio**.

---

## 4. Compilar y ejecutar

```bash
mvn clean package
java -jar target/crud-productos.jar
```

También puedes ejecutar `Main.java` directamente desde tu IDE (NetBeans, IntelliJ, Eclipse).

---

## 5. Usuario por defecto

Al ejecutar la aplicación por primera vez (con la tabla `usuarios` vacía), se crea
automáticamente un usuario administrador con la contraseña ya cifrada:

| Usuario | Contraseña |
|---------|-----------|
| admin   | admin123  |

Se recomienda cambiar esta contraseña o crear un nuevo usuario y eliminar el admin
por defecto en un entorno de producción.

---

## 6. Estructura del proyecto

```
crud-productos/
├── pom.xml
├── .env.example
├── sql/
│   └── schema.sql
└── src/main/java/com/universidad/crud/
    ├── Main.java                  # Punto de entrada
    ├── config/EnvConfig.java      # Lectura del archivo .env
    ├── db/ConexionBD.java         # Conexión JDBC a PostgreSQL
    ├── model/
    │   ├── Usuario.java
    │   └── Producto.java
    ├── dao/
    │   ├── UsuarioDAO.java        # Login y creación de usuarios
    │   └── ProductoDAO.java       # CRUD de productos
    ├── util/PasswordUtil.java     # Cifrado BCrypt
    └── ui/
        ├── LoginFrame.java        # Ventana de login
        └── MainFrame.java         # Ventana principal con JTable y CRUD
```

---

## 7. Notas técnicas

- **Cifrado de contraseñas:** se usa BCrypt (`jbcrypt`), que genera un *salt* distinto
  para cada contraseña, evitando ataques por tablas arcoíris (más seguro que MD5/SHA-256 solos).
- **Conexión a BD:** cada operación DAO abre y cierra su propia conexión con
  `try-with-resources`, evitando fugas de recursos.
- **Login no bloqueante:** `LoginFrame` usa `SwingWorker` para consultar la BD sin
  congelar la interfaz gráfica.
- **Seguridad SQL:** todas las consultas usan `PreparedStatement`, previniendo
  inyección SQL.
