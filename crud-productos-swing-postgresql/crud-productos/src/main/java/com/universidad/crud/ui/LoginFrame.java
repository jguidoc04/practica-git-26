package com.universidad.crud.ui;

import com.universidad.crud.dao.UsuarioDAO;
import com.universidad.crud.model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Ventana de inicio de sesión (login).
 * Valida las credenciales contra la tabla "usuarios",
 * comparando la contraseña con el hash BCrypt almacenado.
 */
public class LoginFrame extends JFrame {

    private final JTextField txtUsername;
    private final JPasswordField txtPassword;
    private final JButton btnLogin;
    private final JLabel lblMensaje;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public LoginFrame() {
        setTitle("Iniciar Sesión - Sistema de Productos");
        setSize(380, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("Acceso al Sistema", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        panel.add(new JLabel("Usuario:"), gbc);
        txtUsername = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtUsername, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Contraseña:"), gbc);
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);

        btnLogin = new JButton("Ingresar");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(btnLogin, gbc);

        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setForeground(Color.RED);
        gbc.gridy = 4;
        panel.add(lblMensaje, gbc);

        add(panel);

        btnLogin.addActionListener(e -> intentarLogin());
        txtPassword.addActionListener(e -> intentarLogin()); // permite Enter para loguear
    }

    private void intentarLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Complete usuario y contraseña.");
            return;
        }

        btnLogin.setEnabled(false);
        lblMensaje.setForeground(Color.GRAY);
        lblMensaje.setText("Validando...");

        // Se usa SwingWorker para no bloquear el hilo de la interfaz
        // mientras se consulta la base de datos.
        new SwingWorker<Usuario, Void>() {
            @Override
            protected Usuario doInBackground() throws SQLException {
                return usuarioDAO.autenticar(username, password);
            }

            @Override
            protected void done() {
                btnLogin.setEnabled(true);
                try {
                    Usuario usuario = get();
                    if (usuario != null) {
                        dispose();
                        SwingUtilities.invokeLater(() -> new MainFrame(usuario).setVisible(true));
                    } else {
                        lblMensaje.setForeground(Color.RED);
                        lblMensaje.setText("Usuario o contraseña incorrectos.");
                        txtPassword.setText("");
                    }
                } catch (Exception ex) {
                    lblMensaje.setForeground(Color.RED);
                    lblMensaje.setText("Error de conexión con la BD.");
                    ex.printStackTrace();
                }
            }
        }.execute();
    }
}
