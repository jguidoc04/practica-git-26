-- ============================================================
-- Script de creación de base de datos: crud_productos_db
-- ============================================================

-- Ejecutar primero (si la base de datos aún no existe):
-- CREATE DATABASE crud_productos_db;

-- Tabla de usuarios (login del sistema)
CREATE TABLE IF NOT EXISTS usuarios (
    id               SERIAL PRIMARY KEY,
    username         VARCHAR(50) UNIQUE NOT NULL,
    password_hash    VARCHAR(100) NOT NULL,
    nombre_completo  VARCHAR(100),
    fecha_creacion   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de productos (entidad principal del CRUD)
CREATE TABLE IF NOT EXISTS productos (
    id               SERIAL PRIMARY KEY,
    nombre           VARCHAR(100) NOT NULL,
    descripcion      TEXT,
    precio           NUMERIC(10,2) NOT NULL CHECK (precio >= 0),
    stock            INTEGER NOT NULL DEFAULT 0 CHECK (stock >= 0),
    categoria        VARCHAR(50),
    fecha_registro   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Nota: el usuario administrador por defecto (admin / admin123)
-- se crea automáticamente al ejecutar la aplicación por primera vez,
-- con la contraseña ya cifrada con BCrypt (ver Main.java).
