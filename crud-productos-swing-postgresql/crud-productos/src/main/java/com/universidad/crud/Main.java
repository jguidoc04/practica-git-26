package com.universidad.crud;

import com.universidad.crud.dao.UsuarioDAO;
import com.universidad.crud.db.ConexionBD;
import com.universidad.crud.ui.LoginFrame;

import javax.swing.*;

/**
 * Punto de entrada de la aplicación.
 *
 * Flujo:
 *  1. Verifica la conexión a la base de datos.
 *  2. Crea el usuario administrador por defecto si la tabla usuarios está vacía.
 *  3. Muestra la ventana de login.
 */
public class Main {

    public static void main(String[] args) {
        // Look and feel nativo del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Si falla, se usa el look and feel por defecto de Swing
        }

        SwingUtilities.invokeLater(() -> {
            if (!ConexionBD.probarConexion()) {
                JOptionPane.showMessageDialog(
                        null,
                        "No se pudo conectar a la base de datos.\n" +
                        "Verifique el archivo .env y que PostgreSQL esté activo.",
                        "Error de conexión",
                        JOptionPane.ERROR_MESSAGE
                );
                System.exit(1);
            }

            try {
                new UsuarioDAO().crearAdminPorDefectoSiNoExiste();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Error al inicializar el usuario administrador:\n" + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

            new LoginFrame().setVisible(true);
        });
    }
}
