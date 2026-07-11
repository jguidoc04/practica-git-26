package com.universidad.crud.db;

import com.universidad.crud.config.EnvConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión JDBC a PostgreSQL utilizando las credenciales
 * cargadas desde el archivo .env mediante EnvConfig.
 */
public class ConexionBD {

    private static final String URL_TEMPLATE = "jdbc:postgresql://%s:%s/%s";

    /**
     * Crea y retorna una nueva conexión a la base de datos.
     * Se abre una conexión nueva por cada operación DAO y se cierra
     * con try-with-resources para evitar fugas de recursos.
     */
    public static Connection obtenerConexion() throws SQLException {
        String url = String.format(
                URL_TEMPLATE,
                EnvConfig.getDbHost(),
                EnvConfig.getDbPort(),
                EnvConfig.getDbName()
        );

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de PostgreSQL", e);
        }

        return DriverManager.getConnection(
                url,
                EnvConfig.getDbUser(),
                EnvConfig.getDbPassword()
        );
    }

    /**
     * Prueba la conexión a la base de datos. Útil para validar
     * la configuración antes de mostrar la ventana de login.
     */
    public static boolean probarConexion() {
        try (Connection conn = obtenerConexion()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
            return false;
        }
    }
}
