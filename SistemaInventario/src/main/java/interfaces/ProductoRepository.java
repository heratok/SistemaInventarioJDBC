package interfaces;

import modelo.Producto;

import java.util.List;

/**
 * Contrato (interfaz) del repositorio de Productos.
 * Define las operaciones CRUD y de consulta que debe implementar
 * cualquier clase DAO de la capa de persistencia.
 *
 * Aplicacion del principio SOLID de Segregacion de Interfaces (ISP):
 * el cliente depende solo de los metodos que utiliza.
 *
 * @author SistemaInventario
 * @version 1.0.0
 */
public interface ProductoRepository {

    /**
     * Inserta un nuevo producto en la base de datos.
     *
     * @param producto producto a registrar (sin id)
     * @return id generado por la base de datos
     * @throws Exception si ocurre un error SQL
     */
    int insertarProducto(Producto producto) throws Exception;

    /**
     * Lista todos los productos ordenados por id ascendente.
     *
     * @return lista de productos
     * @throws Exception si ocurre un error SQL
     */
    List<Producto> listarProductos() throws Exception;

    /**
     * Busca un producto por su identificador.
     *
     * @param idProducto id del producto
     * @return producto encontrado o null si no existe
     * @throws Exception si ocurre un error SQL
     */
    Producto buscarProducto(int idProducto) throws Exception;

    /**
     * Busca productos cuyo nombre contenga el texto indicado
     * (busqueda parcial, no sensible a mayusculas).
     *
     * @param nombre texto a buscar
     * @return lista de productos coincidentes
     * @throws Exception si ocurre un error SQL
     */
    List<Producto> buscarPorNombre(String nombre) throws Exception;

    /**
     * Actualiza todos los campos de un producto existente.
     *
     * @param producto producto con los nuevos valores
     * @return true si se actualizo, false si no se encontro
     * @throws Exception si ocurre un error SQL
     */
    boolean actualizarProducto(Producto producto) throws Exception;

    /**
     * Elimina un producto por su identificador.
     *
     * @param idProducto id del producto
     * @return true si se elimino, false si no se encontro
     * @throws Exception si ocurre un error SQL
     */
    boolean eliminarProducto(int idProducto) throws Exception;

    /**
     * Lista productos ordenados segun el criterio indicado.
     *
     * @param criterio "nombre", "precio" o "stock"
     * @param ascendente true ascendente, false descendente
     * @return lista de productos ordenados
     * @throws Exception si ocurre un error SQL
     */
    List<Producto> listarProductosOrdenados(String criterio, boolean ascendente) throws Exception;
}
