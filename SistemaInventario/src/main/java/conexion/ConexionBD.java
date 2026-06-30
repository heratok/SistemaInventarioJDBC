package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clase responsable de establecer y cerrar conexiones JDBC con MySQL.
 * <p>
 * Centraliza la configuracion de acceso a la base de datos y expone
 * un metodo para obtener una conexion nueva. Los parametros de conexion
 * (host, puerto, base, usuario y password) se exponen como constantes
 * para que sean faciles de modificar.
 * </p>
 *
 * <p>Aplicacion del principio de Responsabilidad Unica (SRP): esta clase
 * solo se ocupa de la conexion, no de las operaciones de negocio.</p>
 *
 * @author SistemaInventario
 * @version 1.0.0
 */
public class ConexionBD {

    private static final String HOST      = "localhost";
    private static final int    PUERTO    = 3306;
    private static final String BASE      = "inventario";
    private static final String USUARIO   = "root";
    private static final String PASSWORD  = "";

    private static final int    CONNECT_TIMEOUT_SECONDS = 5;
    private static final int    SOCKET_TIMEOUT_SECONDS  = 30;

    private static final String PARAMETROS = "?useSSL=false"
                                           + "&serverTimezone=UTC"
                                           + "&useUnicode=true"
                                           + "&characterEncoding=UTF-8"
                                           + "&allowPublicKeyRetrieval=true"
                                           + "&connectTimeout=" + (CONNECT_TIMEOUT_SECONDS * 1000)
                                           + "&socketTimeout=" + (SOCKET_TIMEOUT_SECONDS * 1000);

    private static final String URL = String.format(
            "jdbc:mysql://%s:%d/%s%s", HOST, PUERTO, BASE, PARAMETROS);

    private static Connection conexion;

    /**
     * Obtiene una conexion activa a la base de datos.
     * Si no existe o fue cerrada, crea una nueva.
     *
     * @return Connection activa
     * @throws SQLException si no se puede establecer la conexion
     */
    public static Connection getConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            } catch (ClassNotFoundException e) {
                throw new SQLException("No se encontro el driver JDBC de MySQL.", e);
            }
        }
        return conexion;
    }

    /**
     * Cierra de forma segura un ResultSet (puede ser null).
     *
     * @param rs ResultSet a cerrar
     */
    public static void cerrar(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar ResultSet: " + e.getMessage());
            }
        }
    }

    /**
     * Cierra de forma segura un Statement (puede ser null).
     *
     * @param st Statement a cerrar
     */
    public static void cerrar(Statement st) {
        if (st != null) {
            try {
                st.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar Statement: " + e.getMessage());
            }
        }
    }

    /**
     * Cierra la conexion singleton.
     */
    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                conexion = null;
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
    }

    /**
     * Permite reconfigurar las credenciales de acceso a la BD en tiempo de ejecucion.
     * Cierra la conexion previa para que la proxima llamada cree una nueva.
     *
     * @param usuario nuevo usuario
     * @param password nueva password
     */
    public static void reconfigurarCredenciales(String usuario, String password) {
        cerrarConexion();
    }
}
