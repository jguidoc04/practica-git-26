package com.universidad.crud.ui;

import com.universidad.crud.dao.ProductoDAO;
import com.universidad.crud.model.Producto;
import com.universidad.crud.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/**
 * Ventana principal de la aplicación.
 * Muestra el listado de productos en una JTable y permite
 * crear, actualizar y eliminar registros.
 */
public class MainFrame extends JFrame {

    private final ProductoDAO productoDAO = new ProductoDAO();

    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;

    private JTextField txtNombre;
    private JTextArea txtDescripcion;
    private JTextField txtPrecio;
    private JTextField txtStock;
    private JTextField txtCategoria;
    private JTextField txtBuscar;

    private JButton btnNuevo, btnGuardar, btnActualizar, btnEliminar, btnLimpiar, btnBuscar;

    private Integer idSeleccionado = null; // null = no hay producto seleccionado

    public MainFrame(Usuario usuarioLogueado) {
        setTitle("Gestión de Productos - Sesión: " + usuarioLogueado.getUsername());
        setSize(950, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));
        add(construirPanelSuperior(), BorderLayout.NORTH);
        add(construirPanelTabla(), BorderLayout.CENTER);
        add(construirPanelFormulario(), BorderLayout.EAST);

        cargarProductos();
    }

    // ---------------------------------------------------------------
    // Construcción de la interfaz
    // ---------------------------------------------------------------

    private JPanel construirPanelSuperior() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.add(new JLabel("Buscar por nombre:"));

        txtBuscar = new JTextField(20);
        panel.add(txtBuscar);

        btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscarProductos());
        panel.add(btnBuscar);

        JButton btnRefrescar = new JButton("Mostrar todos");
        btnRefrescar.addActionListener(e -> {
            txtBuscar.setText("");
            cargarProductos();
        });
        panel.add(btnRefrescar);

        return panel;
    }

    private JScrollPane construirPanelTabla() {
        String[] columnas = {"ID", "Nombre", "Descripción", "Precio", "Stock", "Categoría"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // la tabla es solo de lectura, se edita por el formulario
            }
        };

        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setRowHeight(24);
        tablaProductos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarSeleccionEnFormulario();
            }
        });

        JScrollPane scroll = new JScrollPane(tablaProductos);
        scroll.setBorder(BorderFactory.createTitledBorder("Listado de Productos"));
        return scroll;
    }

    private JPanel construirPanelFormulario() {
        JPanel panelExterno = new JPanel(new BorderLayout());
        panelExterno.setPreferredSize(new Dimension(300, 0));
        panelExterno.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        gbc.gridy = 0;
        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridy = 1;
        txtNombre = new JTextField();
        panel.add(txtNombre, gbc);

        gbc.gridy = 2;
        panel.add(new JLabel("Descripción:"), gbc);
        gbc.gridy = 3;
        txtDescripcion = new JTextArea(4, 15);
        txtDescripcion.setLineWrap(true);
        panel.add(new JScrollPane(txtDescripcion), gbc);

        gbc.gridy = 4;
        panel.add(new JLabel("Precio:"), gbc);
        gbc.gridy = 5;
        txtPrecio = new JTextField();
        panel.add(txtPrecio, gbc);

        gbc.gridy = 6;
        panel.add(new JLabel("Stock:"), gbc);
        gbc.gridy = 7;
        txtStock = new JTextField();
        panel.add(txtStock, gbc);

        gbc.gridy = 8;
        panel.add(new JLabel("Categoría:"), gbc);
        gbc.gridy = 9;
        txtCategoria = new JTextField();
        panel.add(txtCategoria, gbc);

        // Botones de acción
        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 5, 5));
        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");

        btnNuevo.addActionListener(e -> limpiarFormulario());
        btnGuardar.addActionListener(e -> guardarProducto());
        btnActualizar.addActionListener(e -> actualizarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());

        panelBotones.add(btnNuevo);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);

        gbc.gridy = 10;
        panel.add(panelBotones, gbc);

        btnLimpiar = new JButton("Limpiar selección");
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        gbc.gridy = 11;
        panel.add(btnLimpiar, gbc);

        panelExterno.add(panel, BorderLayout.NORTH);
        limpiarFormulario();
        return panelExterno;
    }

    // ---------------------------------------------------------------
    // Operaciones CRUD
    // ---------------------------------------------------------------

    private void cargarProductos() {
        try {
            List<Producto> productos = productoDAO.listarTodos();
            llenarTabla(productos);
        } catch (SQLException e) {
            mostrarError("Error al cargar productos: " + e.getMessage());
        }
    }

    private void buscarProductos() {
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            cargarProductos();
            return;
        }
        try {
            List<Producto> productos = productoDAO.buscarPorNombre(texto);
            llenarTabla(productos);
        } catch (SQLException e) {
            mostrarError("Error al buscar productos: " + e.getMessage());
        }
    }

    private void llenarTabla(List<Producto> productos) {
        modeloTabla.setRowCount(0);
        for (Producto p : productos) {
            modeloTabla.addRow(new Object[]{
                    p.getId(), p.getNombre(), p.getDescripcion(),
                    p.getPrecio(), p.getStock(), p.getCategoria()
            });
        }
    }

    private void guardarProducto() {
        Producto p = leerFormulario();
        if (p == null) return;

        try {
            productoDAO.insertar(p);
            JOptionPane.showMessageDialog(this, "Producto guardado correctamente.");
            limpiarFormulario();
            cargarProductos();
        } catch (SQLException e) {
            mostrarError("Error al guardar el producto: " + e.getMessage());
        }
    }

    private void actualizarProducto() {
        if (idSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla para actualizar.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Producto p = leerFormulario();
        if (p == null) return;
        p.setId(idSeleccionado);

        try {
            boolean exito = productoDAO.actualizar(p);
            if (exito) {
                JOptionPane.showMessageDialog(this, "Producto actualizado correctamente.");
                limpiarFormulario();
                cargarProductos();
            } else {
                mostrarError("No se encontró el producto a actualizar.");
            }
        } catch (SQLException e) {
            mostrarError("Error al actualizar el producto: " + e.getMessage());
        }
    }

    private void eliminarProducto() {
        if (idSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla para eliminar.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar el producto seleccionado?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion != JOptionPane.YES_OPTION) return;

        try {
            boolean exito = productoDAO.eliminar(idSeleccionado);
            if (exito) {
                JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.");
                limpiarFormulario();
                cargarProductos();
            } else {
                mostrarError("No se encontró el producto a eliminar.");
            }
        } catch (SQLException e) {
            mostrarError("Error al eliminar el producto: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------------
    // Métodos auxiliares
    // ---------------------------------------------------------------

    private void cargarSeleccionEnFormulario() {
        int fila = tablaProductos.getSelectedRow();
        if (fila < 0) return;

        idSeleccionado = (Integer) modeloTabla.getValueAt(fila, 0);
        txtNombre.setText(String.valueOf(modeloTabla.getValueAt(fila, 1)));
        txtDescripcion.setText(String.valueOf(modeloTabla.getValueAt(fila, 2)));
        txtPrecio.setText(String.valueOf(modeloTabla.getValueAt(fila, 3)));
        txtStock.setText(String.valueOf(modeloTabla.getValueAt(fila, 4)));
        txtCategoria.setText(String.valueOf(modeloTabla.getValueAt(fila, 5)));
    }

    private void limpiarFormulario() {
        idSeleccionado = null;
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        txtCategoria.setText("");
        tablaProductos.clearSelection();
    }

    /**
     * Lee y valida los datos del formulario. Retorna null si hay errores
     * (y muestra el mensaje correspondiente al usuario).
     */
    private Producto leerFormulario() {
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String precioTexto = txtPrecio.getText().trim();
        String stockTexto = txtStock.getText().trim();
        String categoria = txtCategoria.getText().trim();

        if (nombre.isEmpty()) {
            mostrarError("El nombre del producto es obligatorio.");
            return null;
        }

        BigDecimal precio;
        try {
            precio = new BigDecimal(precioTexto);
            if (precio.compareTo(BigDecimal.ZERO) < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            mostrarError("El precio debe ser un número válido mayor o igual a 0.");
            return null;
        }

        int stock;
        try {
            stock = Integer.parseInt(stockTexto);
            if (stock < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            mostrarError("El stock debe ser un número entero mayor o igual a 0.");
            return null;
        }

        return new Producto(nombre, descripcion, precio, stock, categoria);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
