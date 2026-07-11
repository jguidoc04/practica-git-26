package com.universidad.crud.config;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * Clase encargada de cargar y exponer las variables de entorno
 * definidas en el archivo .env (credenciales de la base de datos).
 *
 * Usa un patrón Singleton para cargar el archivo una sola vez.
 */
public class EnvConfig {

    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing() // evita que la app crashee si no existe el .env
            .load();

    private EnvConfig() {
        // Clase de utilidad, no se instancia
    }

    public static String getDbHost() {
        return getOrDefault("DB_HOST", "localhost");
    }

    public static String getDbPort() {
        return getOrDefault("DB_PORT", "5432");
    }

    public static String getDbName() {
        return getOrDefault("DB_NAME", "crud_productos_db");
    }

    public static String getDbUser() {
        return getOrDefault("DB_USER", "postgres");
    }

    public static String getDbPassword() {
        return getOrDefault("DB_PASSWORD", "");
    }

    private static String getOrDefault(String key, String defaultValue) {
        String value = dotenv.get(key);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }
}
