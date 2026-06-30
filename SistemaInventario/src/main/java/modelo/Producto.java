package modelo;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Clase modelo (entidad) que representa un Producto del sistema de inventario.
 * Contiene los atributos basicos y metodos de acceso (getters/setters),
 * constructores y representacion en texto.
 *
 * @author SistemaInventario
 * @version 1.0.0
 */
public class Producto {

    private int idProducto;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private int stock;

    /**
     * Constructor vacio.
     */
    public Producto() {
    }

    /**
     * Constructor sin id (util para registrar un producto nuevo).
     *
     * @param nombre      nombre del producto
     * @param descripcion descripcion del producto
     * @param precio      precio unitario
     * @param stock       cantidad disponible
     */
    public Producto(String nombre, String descripcion, BigDecimal precio, int stock) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }

    /**
     * Constructor completo (util para actualizar o mapear desde la BD).
     *
     * @param idProducto  identificador del producto
     * @param nombre      nombre del producto
     * @param descripcion descripcion del producto
     * @param precio      precio unitario
     * @param stock       cantidad disponible
     */
    public Producto(int idProducto, String nombre, String descripcion, BigDecimal precio, int stock) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format(
                "Producto{id=%d, nombre='%s', descripcion='%s', precio=%.2f, stock=%d}",
                idProducto, nombre, descripcion, precio, stock);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto)) return false;
        Producto p = (Producto) o;
        return idProducto == p.idProducto;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProducto);
    }
}
