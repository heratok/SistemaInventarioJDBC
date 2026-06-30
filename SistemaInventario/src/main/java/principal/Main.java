package principal;

import conexion.ConexionBD;
import dao.ProductoDAO;
import interfaces.ProductoRepository;
import modelo.Producto;
import util.Menu;
import util.ScannerUtil;

import java.util.List;
import java.util.Scanner;

/**
 * Clase principal del Sistema de Gestion de Inventario.
 * <p>
 * Punto de entrada de la aplicacion. Implementa la capa de Control
 * del patron MVC: recibe la entrada del usuario, la traduce a
 * operaciones del repositorio ({@link ProductoRepository}) y delega
 * la salida a la vista de consola ({@link Menu}).
 * </p>
 *
 * <p>Responsabilidad: orquestar el flujo de la aplicacion (SRP).</p>
 *
 * @author SistemaInventario
 * @version 1.0.0
 */
public class Main {

    private final Scanner scanner;
    private final ScannerUtil scannerUtil;
    private final ProductoRepository productoRepository;

    /**
     * Constructor: inicializa dependencias.
     */
    public Main() {
        this.scanner = new Scanner(System.in);
        this.scannerUtil = new ScannerUtil(scanner);
        this.productoRepository = new ProductoDAO();
    }

    /**
     * Metodo principal de ejecucion.
     *
     * @param args argumentos de linea de comando (no se usan)
     */
    public static void main(String[] args) {
        Main app = new Main();
        app.iniciar();
    }

    /**
     * Arranca el bucle principal del menu.
     */
    public void iniciar() {
        Menu.mostrarBanner();
        Menu.info("Conexion JDBC cargada. Bienvenido al sistema.");
        Menu.separador();

        boolean continuar = true;
        while (continuar) {
            try {
                Menu.mostrarMenuPrincipal();
                String opcion = scanner.nextLine().trim();
                Menu.separador();

                switch (opcion) {
                    case "1": registrarProducto();        break;
                    case "2": listarProductos();          break;
                    case "3": buscarProductoPorId();      break;
                    case "4": buscarProductoPorNombre();  break;
                    case "5": actualizarProducto();       break;
                    case "6": eliminarProducto();         break;
                    case "7": listarProductosOrdenados(); break;
                    case "0":
                        continuar = confirmarSalida();
                        if (continuar) {
                            Menu.info("Operacion cancelada. Continuando...");
                        }
                        break;
                    default:
                        Menu.error("Opcion invalida. Intente nuevamente.");
                }
            } catch (Exception e) {
                Menu.error("Error inesperado: " + e.getMessage());
            }
            Menu.separador();
        }

        Menu.info("Cerrando conexion a la base de datos...");
        ConexionBD.cerrarConexion();
        scanner.close();
        Menu.exito("Hasta pronto.");
    }

    /**
     * Pide confirmacion para salir del sistema.
     *
     * @return true si confirma la salida
     */
    private boolean confirmarSalida() {
        return scannerUtil.leerConfirmacion(
                Menu.color("amarillo", "Desea salir del sistema? (S/N): "));
    }

    /**
     * Opcion 1: registrar un producto nuevo.
     */
    private void registrarProducto() {
        try {
            Menu.info("=== REGISTRAR PRODUCTO ===");
            String nombre = scannerUtil.leerTexto("Ingrese el nombre: ");
            String descripcion = scannerUtil.leerTexto("Ingrese la descripcion: ");
            java.math.BigDecimal precio = scannerUtil.leerPrecio("Ingrese el precio: $");
            int stock = scannerUtil.leerEnteroPositivo("Ingrese el stock: ");

            Producto nuevo = new Producto(nombre, descripcion, precio, stock);
            int idGenerado = productoRepository.insertarProducto(nuevo);

            Menu.exito("Producto registrado correctamente con ID " + idGenerado + ".");
        } catch (Exception e) {
            Menu.error("No se pudo registrar el producto: " + e.getMessage());
        }
    }

    /**
     * Opcion 2: listar todos los productos.
     */
    private void listarProductos() {
        try {
            Menu.info("=== LISTADO DE PRODUCTOS ===");
            List<Producto> productos = productoRepository.listarProductos();
            Menu.mostrarTablaProductos(productos);
        } catch (Exception e) {
            Menu.error("No se pudieron listar los productos: " + e.getMessage());
        }
    }

    /**
     * Opcion 3: buscar un producto por su ID.
     */
    private void buscarProductoPorId() {
        try {
            Menu.info("=== BUSCAR PRODUCTO POR ID ===");
            int id = scannerUtil.leerEntero("Ingrese el ID del producto: ");
            Producto p = productoRepository.buscarProducto(id);
            if (p == null) {
                Menu.error("No existe un producto con ID " + id + ".");
            } else {
                Menu.mostrarTablaProductos(List.of(p));
            }
        } catch (Exception e) {
            Menu.error("Error al buscar el producto: " + e.getMessage());
        }
    }

    /**
     * Opcion 4: buscar productos por coincidencia parcial en el nombre.
     */
    private void buscarProductoPorNombre() {
        try {
            Menu.info("=== BUSCAR PRODUCTO POR NOMBRE ===");
            String texto = scannerUtil.leerTexto("Ingrese el texto a buscar: ");
            List<Producto> productos = productoRepository.buscarPorNombre(texto);
            if (productos.isEmpty()) {
                Menu.error("No se encontraron productos que contengan: \"" + texto + "\".");
            } else {
                Menu.mostrarTablaProductos(productos);
            }
        } catch (Exception e) {
            Menu.error("Error en la busqueda: " + e.getMessage());
        }
    }

    /**
     * Opcion 5: actualizar todos los campos de un producto existente.
     */
    private void actualizarProducto() {
        try {
            Menu.info("=== ACTUALIZAR PRODUCTO ===");
            int id = scannerUtil.leerEntero("Ingrese el ID del producto a actualizar: ");
            Producto existente = productoRepository.buscarProducto(id);
            if (existente == null) {
                Menu.error("No existe un producto con ID " + id + ". No se puede actualizar.");
                return;
            }
            Menu.mostrarTablaProductos(List.of(existente));
            Menu.info("Ingrese los nuevos valores:");

            String nombre = scannerUtil.leerTexto("Nuevo nombre: ");
            String descripcion = scannerUtil.leerTexto("Nueva descripcion: ");
            java.math.BigDecimal precio = scannerUtil.leerPrecio("Nuevo precio: $");
            int stock = scannerUtil.leerEnteroPositivo("Nuevo stock: ");

            existente.setNombre(nombre);
            existente.setDescripcion(descripcion);
            existente.setPrecio(precio);
            existente.setStock(stock);

            boolean actualizado = productoRepository.actualizarProducto(existente);
            if (actualizado) {
                Menu.exito("Producto con ID " + id + " actualizado correctamente.");
            } else {
                Menu.error("No se pudo actualizar el producto.");
            }
        } catch (Exception e) {
            Menu.error("Error al actualizar el producto: " + e.getMessage());
        }
    }

    /**
     * Opcion 6: eliminar un producto por su ID, previa confirmacion.
     */
    private void eliminarProducto() {
        try {
            Menu.info("=== ELIMINAR PRODUCTO ===");
            int id = scannerUtil.leerEntero("Ingrese el ID del producto a eliminar: ");
            Producto existente = productoRepository.buscarProducto(id);
            if (existente == null) {
                Menu.error("No existe un producto con ID " + id + ". No se puede eliminar.");
                return;
            }
            Menu.mostrarTablaProductos(List.of(existente));
            boolean confirma = scannerUtil.leerConfirmacion(
                    Menu.color("rojo", "Esta seguro de eliminar este producto? (S/N): "));
            if (!confirma) {
                Menu.info("Operacion cancelada por el usuario.");
                return;
            }
            boolean eliminado = productoRepository.eliminarProducto(id);
            if (eliminado) {
                Menu.exito("Producto con ID " + id + " eliminado correctamente.");
            } else {
                Menu.error("No se pudo eliminar el producto.");
            }
        } catch (Exception e) {
            Menu.error("Error al eliminar el producto: " + e.getMessage());
        }
    }

    /**
     * Opcion 7: listar productos con criterio de ordenamiento.
     */
    private void listarProductosOrdenados() {
        try {
            Menu.info("=== LISTAR PRODUCTOS ORDENADOS ===");
            Menu.mostrarSubMenuOrdenamiento();
            int opcionCriterio = scannerUtil.leerEntero("Criterio (1-3): ");
            String criterio;
            switch (opcionCriterio) {
                case 1: criterio = "nombre"; break;
                case 2: criterio = "precio"; break;
                case 3: criterio = "stock";  break;
                default:
                    Menu.error("Criterio invalido.");
                    return;
            }

            Menu.mostrarSubMenuSentido();
            int opcionSentido = scannerUtil.leerEntero("Sentido (1-2): ");
            boolean ascendente;
            switch (opcionSentido) {
                case 1: ascendente = true;  break;
                case 2: ascendente = false; break;
                default:
                    Menu.error("Sentido invalido.");
                    return;
            }

            List<Producto> productos = productoRepository.listarProductosOrdenados(criterio, ascendente);
            Menu.mostrarTablaProductos(productos);
        } catch (Exception e) {
            Menu.error("Error al listar productos ordenados: " + e.getMessage());
        }
    }
}
