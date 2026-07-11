package com.universidad.crud.util;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Utilidad para el cifrado y verificación de contraseñas usando BCrypt.
 *
 * BCrypt genera automáticamente un "salt" distinto para cada contraseña,
 * por lo que dos usuarios con la misma contraseña tendrán hashes distintos.
 * Esto lo hace mucho más seguro que usar MD5 o SHA-256 "a secas".
 */
public class PasswordUtil {

    private static final int ROUNDS_SALT = 12; // factor de costo del algoritmo

    private PasswordUtil() {
        // Clase de utilidad, no se instancia
    }

    /**
     * Cifra una contraseña en texto plano y devuelve el hash
     * que debe almacenarse en la base de datos.
     */
    public static String hashPassword(String passwordPlano) {
        String salt = BCrypt.gensalt(ROUNDS_SALT);
        return BCrypt.hashpw(passwordPlano, salt);
    }

    /**
     * Verifica si una contraseña en texto plano corresponde
     * al hash almacenado en la base de datos.
     */
    public static boolean verificarPassword(String passwordPlano, String hashAlmacenado) {
        if (passwordPlano == null || hashAlmacenado == null) {
            return false;
        }
        try {
            return BCrypt.checkpw(passwordPlano, hashAlmacenado);
        } catch (IllegalArgumentException e) {
            // Se lanza si el hash almacenado tiene un formato inválido
            return false;
        }
    }
}
