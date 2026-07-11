package com.universidad.crud.dao;

import com.universidad.crud.db.ConexionBD;
import com.universidad.crud.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos para la tabla "productos".
 * Implementa las operaciones CRUD (Crear, Leer, Actualizar, Eliminar).
 */
public class ProductoDAO {

    /**
     * Retorna la lista completa de productos ordenada por id.
     */
    public List<Producto> listarTodos() throws SQLException {
        String sql = "SELECT id, nombre, descripcion, precio, stock, categoria, fecha_registro " +
                     "FROM productos ORDER BY id";

        List<Producto> productos = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                productos.add(mapearProducto(rs));
            }
        }
        return productos;
    }

    /**
     * Busca productos cuyo nombre contenga el texto indicado (búsqueda parcial).
     */
    public List<Producto> buscarPorNombre(String texto) throws SQLException {
        String sql = "SELECT id, nombre, descripcion, precio, stock, categoria, fecha_registro " +
                     "FROM productos WHERE LOWER(nombre) LIKE LOWER(?) ORDER BY id";

        List<Producto> productos = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    productos.add(mapearProducto(rs));
                }
            }
        }
        return productos;
    }

    /**
     * Inserta un nuevo producto y retorna el id generado.
     */
    public int insertar(Producto p) throws SQLException {
        String sql = "INSERT INTO productos (nombre, descripcion, precio, stock, categoria) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setBigDecimal(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getCategoria());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    /**
     * Actualiza un producto existente identificado por su id.
     */
    public boolean actualizar(Producto p) throws SQLException {
        String sql = "UPDATE productos SET nombre = ?, descripcion = ?, precio = ?, " +
                     "stock = ?, categoria = ? WHERE id = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setBigDecimal(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getCategoria());
            ps.setInt(6, p.getId());

            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Elimina un producto por su id.
     */
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Convierte una fila del ResultSet en un objeto Producto.
     */
    private Producto mapearProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setId(rs.getInt("id"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setPrecio(rs.getBigDecimal("precio"));
        p.setStock(rs.getInt("stock"));
        p.setCategoria(rs.getString("categoria"));

        Timestamp ts = rs.getTimestamp("fecha_registro");
        if (ts != null) {
            p.setFechaRegistro(ts.toLocalDateTime());
        }
        return p;
    }
}
