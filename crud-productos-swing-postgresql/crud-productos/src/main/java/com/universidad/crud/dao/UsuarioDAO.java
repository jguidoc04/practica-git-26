package com.universidad.crud.dao;

import com.universidad.crud.db.ConexionBD;
import com.universidad.crud.model.Usuario;
import com.universidad.crud.util.PasswordUtil;

import java.sql.*;

/**
 * Acceso a datos para la tabla "usuarios".
 * Contiene la lógica de autenticación (login) del sistema.
 */
public class UsuarioDAO {

    /**
     * Busca un usuario por su nombre de usuario (username).
     * Retorna null si no existe.
     */
    public Usuario buscarPorUsername(String username) throws SQLException {
        String sql = "SELECT id, username, password_hash, nombre_completo " +
                     "FROM usuarios WHERE username = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password_hash"),
                            rs.getString("nombre_completo")
                    );
                }
            }
        }
        return null;
    }

    /**
     * Valida las credenciales de login comparando la contraseña
     * en texto plano contra el hash BCrypt almacenado.
     *
     * @return el Usuario autenticado, o null si las credenciales son inválidas.
     */
    public Usuario autenticar(String username, String passwordPlano) throws SQLException {
        Usuario usuario = buscarPorUsername(username);
        if (usuario == null) {
            return null;
        }
        boolean coincide = PasswordUtil.verificarPassword(passwordPlano, usuario.getPasswordHash());
        return coincide ? usuario : null;
    }

    /**
     * Inserta un nuevo usuario, cifrando la contraseña antes de guardarla.
     */
    public void insertar(String username, String passwordPlano, String nombreCompleto) throws SQLException {
        String sql = "INSERT INTO usuarios (username, password_hash, nombre_completo) VALUES (?, ?, ?)";
        String hash = PasswordUtil.hashPassword(passwordPlano);

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, hash);
            ps.setString(3, nombreCompleto);
            ps.executeUpdate();
        }
    }

    /**
     * Verifica si ya existe al menos un usuario en la tabla.
     */
    public boolean existeAlgunUsuario() throws SQLException {
        String sql = "SELECT COUNT(*) FROM usuarios";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() && rs.getInt(1) > 0;
        }
    }

    /**
     * Crea el usuario administrador por defecto (admin / admin123)
     * únicamente si todavía no existe ningún usuario en la tabla.
     * Se llama al iniciar la aplicación (ver Main.java).
     */
    public void crearAdminPorDefectoSiNoExiste() throws SQLException {
        if (!existeAlgunUsuario()) {
            insertar("admin", "admin123", "Administrador del Sistema");
            System.out.println("Usuario administrador creado -> usuario: admin | contraseña: admin123");
        }
    }
}
