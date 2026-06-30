package util;

import modelo.Producto;

import java.util.List;

/**
 * Clase utilitaria de presentacion en consola.
 * <p>
 * Concentra la logica de:
 * <ul>
 *   <li>Colores ANSI para la salida</li>
 *   <li>Banner ASCII del sistema</li>
 *   <li>Impresion del menu principal</li>
 *   <li>Impresion de la tabla de productos</li>
 * </ul>
 * Aplicacion del principio de Responsabilidad Unica (SRP): la vista
 * de consola no se mezcla con la logica de negocio.
 * </p>
 *
 * @author SistemaInventario
 * @version 1.0.0
 */
public class Menu {

    // ===================== Codigos ANSI =====================
    private static final String RESET   = "\u001B[0m";
    private static final String NEGRITA = "\u001B[1m";
    private static final String ROJO    = "\u001B[31m";
    private static final String VERDE   = "\u001B[32m";
    private static final String AMARILLO= "\u001B[33m";
    private static final String AZUL    = "\u001B[34m";
    private static final String CYAN    = "\u001B[36m";
    private static final String BLANCO  = "\u001B[37m";

    /**
     * Devuelve un texto envuelto en el color ANSI solicitado.
     * Si la consola no soporta ANSI (por ejemplo, redireccion a archivo),
     * devuelve el texto sin modificar.
     *
     * @param color nombre del color: "rojo", "verde", "amarillo", "azul", "cyan", "blanco", "negrita"
     * @param texto texto a colorear
     * @return texto con codigos ANSI o sin ellos si no aplica
     */
    public static String color(String color, String texto) {
        String codigo;
        switch (color == null ? "" : color.toLowerCase()) {
            case "rojo":     codigo = ROJO;     break;
            case "verde":    codigo = VERDE;    break;
            case "amarillo": codigo = AMARILLO; break;
            case "azul":     codigo = AZUL;     break;
            case "cyan":     codigo = CYAN;     break;
            case "blanco":   codigo = BLANCO;   break;
            case "negrita":  codigo = NEGRITA;  break;
            default:         return texto;
        }
        return codigo + texto + RESET;
    }

    /**
     * Imprime el banner ASCII del sistema al iniciar la aplicacion.
     */
    public static void mostrarBanner() {
        String banner =
            "  ____            _ _   ___           _                          _       _               \n"
          + " / ___| _ __  ___(_|_) |_ _|_ __ ___ | |__   ___ _ __ ___   __ _(_)_ __ (_)_______ _ __  \n"
          + " \\___ \\| '_ \\/ __| | |  | || '_ ` _ \\| '_ \\ / _ \\ '_ ` _ \\ / _` | | '_ \\| |_  / _ \\ '__| \n"
          + "  ___) | |_) \\__ \\ | |  | || | | | | | |_) |  __/ | | | | | (_| | | | | | |/ /  __/ |    \n"
          + " |____/| .__/|___/_|_| |___|_| |_| |_|_.__/ \\___|_| |_| |_|\\__,_|_|_| |_|_/___\\___|_|    \n"
          + "       |_|                                                                                \n";

        System.out.println(color("cyan", banner));
        System.out.println(color("amarillo",
                "        >> Sistema de Gestion de Pedidos, Ventas e Inventario - v1.0.0 <<"));
        System.out.println(color("verde",
                "        >> JDBC + MySQL + MVC + DAO - Proyecto Academico SENA <<\n"));
    }

    /**
     * Muestra el menu principal con las opciones CRUD y salir.
     */
    public static void mostrarMenuPrincipal() {
        System.out.println(color("negrita", color("cyan", "================ MENU ================")));
        System.out.println(color("blanco",  "  1. Registrar producto"));
        System.out.println(color("blanco",  "  2. Listar productos"));
        System.out.println(color("blanco",  "  3. Buscar producto por ID"));
        System.out.println(color("blanco",  "  4. Buscar producto por nombre"));
        System.out.println(color("blanco",  "  5. Actualizar producto"));
        System.out.println(color("blanco",  "  6. Eliminar producto"));
        System.out.println(color("blanco",  "  7. Listar productos ordenados"));
        System.out.println(color("blanco",  "  0. Salir"));
        System.out.println(color("negrita", color("cyan", "======================================")));
        System.out.print(color("amarillo", "Seleccione una opcion: "));
    }

    /**
     * Muestra un submenu para elegir el criterio de ordenamiento.
     */
    public static void mostrarSubMenuOrdenamiento() {
        System.out.println(color("negrita", color("cyan", "------ Ordenar por ------")));
        System.out.println(color("blanco",  "  1. Nombre"));
        System.out.println(color("blanco",  "  2. Precio"));
        System.out.println(color("blanco",  "  3. Stock"));
        System.out.println(color("negrita", color("cyan", "-----------------------")));
    }

    /**
     * Muestra el submenu para elegir el sentido del ordenamiento.
     */
    public static void mostrarSubMenuSentido() {
        System.out.println(color("negrita", color("cyan", "------ Sentido ------")));
        System.out.println(color("blanco",  "  1. Ascendente (A-Z / menor a mayor)"));
        System.out.println(color("blanco",  "  2. Descendente (Z-A / mayor a menor)"));
        System.out.println(color("negrita", color("cyan", "---------------------")));
    }

    /**
     * Imprime una tabla formateada con el listado de productos.
     *
     * @param productos lista de productos a mostrar
     */
    public static void mostrarTablaProductos(List<Producto> productos) {
        if (productos == null || productos.isEmpty()) {
            System.out.println(color("amarillo", "[!] No hay productos para mostrar."));
            return;
        }

        String formato = "| %-4s | %-30s | %-40s | %12s | %6s |%n";
        String separador = "+------+--------------------------------+------------------------------------------+------------+--------+%n";

        System.out.println(color("negrita", color("cyan",
                "\n+------+--------------------------------+------------------------------------------+------------+--------+")));
        System.out.printf(color("negrita", color("cyan", formato)),
                "ID", "NOMBRE", "DESCRIPCION", "PRECIO", "STOCK");
        System.out.print(color("negrita", color("cyan", separador)));

        for (Producto p : productos) {
            String nombre = truncar(p.getNombre(), 30);
            String descripcion = truncar(p.getDescripcion(), 40);
            System.out.printf(color("blanco", formato),
                    p.getIdProducto(),
                    nombre,
                    descripcion,
                    String.format("$%,.2f", p.getPrecio()),
                    p.getStock());
        }
        System.out.print(color("negrita", color("cyan", separador)));
        System.out.println(color("verde", "Total de productos: " + productos.size() + "\n"));
    }

    /**
     * Trunca un texto a la longitud maxima indicada.
     *
     * @param texto texto original
     * @param max   longitud maxima
     * @return texto truncado con elipsis si corresponde
     */
    private static String truncar(String texto, int max) {
        if (texto == null) return "";
        if (texto.length() <= max) return texto;
        return texto.substring(0, max - 3) + "...";
    }

    /**
     * Imprime un mensaje de exito.
     *
     * @param mensaje texto del mensaje
     */
    public static void exito(String mensaje) {
        System.out.println(color("verde", "[OK] " + mensaje));
    }

    /**
     * Imprime un mensaje de error.
     *
     * @param mensaje texto del mensaje
     */
    public static void error(String mensaje) {
        System.out.println(color("rojo", "[ERROR] " + mensaje));
    }

    /**
     * Imprime un mensaje informativo.
     *
     * @param mensaje texto del mensaje
     */
    public static void info(String mensaje) {
        System.out.println(color("cyan", "[INFO] " + mensaje));
    }

    /**
     * Imprime un separador visual.
     */
    public static void separador() {
        System.out.println(color("cyan",
                "----------------------------------------------------------------------"));
    }
}
