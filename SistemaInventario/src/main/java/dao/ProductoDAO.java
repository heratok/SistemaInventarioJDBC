package dao;

import conexion.ConexionBD;
import interfaces.ProductoRepository;
import modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion JDBC del repositorio de Productos.
 * <p>
 * Aplica el patron DAO y la segregacion de interfaces (DIP): depende de
 * {@link ProductoRepository} en lugar de tipos concretos. Todas las consultas
 * usan {@link PreparedStatement} para evitar inyeccion SQL.
 * </p>
 * <p>
 * Cada metodo sigue la estructura recomendada:
 * <ol>
 *   <li>Abrir conexion</li>
 *   <li>Preparar la sentencia SQL parametrizada</li>
 *   <li>Ejecutar y procesar el {@link ResultSet}</li>
 *   <li>Cerrar automaticamente los recursos con try-with-resources</li>
 * </ol>
 * </p>
 *
 * @author SistemaInventario
 * @version 1.0.0
 */
public class ProductoDAO implements ProductoRepository {

    private static final String SQL_INSERT =
            "INSERT INTO producto (nombre, descripcion, precio, stock) VALUES (?, ?, ?, ?)";

    private static final String SQL_SELECT_ALL =
            "SELECT id_producto, nombre, descripcion, precio, stock FROM producto ORDER BY id_producto ASC";

    private static final String SQL_SELECT_BY_ID =
            "SELECT id_producto, nombre, descripcion, precio, stock FROM producto WHERE id_producto = ?";

    private static final String SQL_SELECT_BY_NOMBRE =
            "SELECT id_producto, nombre, descripcion, precio, stock FROM producto "
          + "WHERE LOWER(nombre) LIKE LOWER(?) ORDER BY id_producto ASC";

    private static final String SQL_UPDATE =
            "UPDATE producto SET nombre = ?, descripcion = ?, precio = ?, stock = ? WHERE id_producto = ?";

    private static final String SQL_DELETE =
            "DELETE FROM producto WHERE id_producto = ?";

    /**
     * {@inheritDoc}
     */
    @Override
    public int insertarProducto(Producto producto) throws Exception {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio().doubleValue());
            ps.setInt(4, producto.getStock());

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo insertar el producto, ninguna fila afectada.");
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    producto.setIdProducto(id);
                    return id;
                } else {
                    throw new SQLException("No se obtuvo el ID generado del producto.");
                }
            }
        } catch (SQLException e) {
            throw new Exception("Error al insertar el producto: " + e.getMessage(), e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Producto> listarProductos() throws Exception {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                productos.add(mapearProducto(rs));
            }
        } catch (SQLException e) {
            throw new Exception("Error al listar los productos: " + e.getMessage(), e);
        }
        return productos;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Producto buscarProducto(int idProducto) throws Exception {
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_ID)) {

            ps.setInt(1, idProducto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearProducto(rs);
                }
            }
        } catch (SQLException e) {
            throw new Exception("Error al buscar el producto: " + e.getMessage(), e);
        }
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Producto> buscarPorNombre(String nombre) throws Exception {
        List<Producto> productos = new ArrayList<>();
        if (nombre == null || nombre.trim().isEmpty()) {
            return productos;
        }
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_NOMBRE)) {

            ps.setString(1, "%" + nombre.trim() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    productos.add(mapearProducto(rs));
                }
            }
        } catch (SQLException e) {
            throw new Exception("Error al buscar productos por nombre: " + e.getMessage(), e);
        }
        return productos;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean actualizarProducto(Producto producto) throws Exception {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio().doubleValue());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getIdProducto());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new Exception("Error al actualizar el producto: " + e.getMessage(), e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean eliminarProducto(int idProducto) throws Exception {
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new Exception("Error al eliminar el producto: " + e.getMessage(), e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Producto> listarProductosOrdenados(String criterio, boolean ascendente) throws Exception {
        String columna;
        switch (criterio == null ? "" : criterio.toLowerCase()) {
            case "nombre": columna = "nombre"; break;
            case "precio": columna = "precio"; break;
            case "stock":  columna = "stock";  break;
            default: throw new IllegalArgumentException(
                    "Criterio invalido. Use: nombre, precio o stock.");
        }
        String sentido = ascendente ? "ASC" : "DESC";
        String sql = "SELECT id_producto, nombre, descripcion, precio, stock FROM producto "
                   + "ORDER BY " + columna + " " + sentido + ", id_producto ASC";

        List<Producto> productos = new ArrayList<>();
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                productos.add(mapearProducto(rs));
            }
        } catch (SQLException e) {
            throw new Exception("Error al listar productos ordenados: " + e.getMessage(), e);
        }
        return productos;
    }

    /**
     * Convierte la fila actual de un ResultSet en un objeto Producto.
     * La columna de precio se lee como String para preservar la precision
     * del DECIMAL de MySQL al construir el BigDecimal.
     *
     * @param rs ResultSet posicionado en una fila valida
     * @return objeto Producto mapeado
     * @throws SQLException si ocurre un error de lectura
     */
    private Producto mapearProducto(ResultSet rs) throws SQLException {
        int id = rs.getInt("id_producto");
        String nombre = rs.getString("nombre");
        String descripcion = rs.getString("descripcion");
        java.math.BigDecimal precio = new java.math.BigDecimal(rs.getString("precio"));
        int stock = rs.getInt("stock");
        return new Producto(id, nombre, descripcion, precio, stock);
    }
}
