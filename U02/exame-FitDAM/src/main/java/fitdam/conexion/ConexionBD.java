package fitdam.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión con la base de datos del gimnasio FitDAM usando el patrón SINGLETON.
 *
 * El patrón Singleton garantiza que de esta clase solo existe UN objeto en
 * todo el programa. Así todos los DAO comparten la misma conexión y no se
 * abre una conexión nueva cada vez que se hace una operación.
 *
 * Cómo se consigue:
 * 1. El constructor es privado: nadie puede hacer new ConexionBD() desde fuera.
 * 2. Un atributo static guarda el único objeto.
 * 3. El método static getInstancia() crea el objeto la primera vez y
 *    las siguientes veces devuelve siempre el mismo.
 *
 * Uso:
 * - Obtener la conexión compartida: ConexionBD.getInstancia().getConexion();
 * - Cerrarla al salir del programa: ConexionBD.getInstancia().cerrarConexion();
 *
 * @author ProfesoradoDAM
 */
public final class ConexionBD {

    /** El único objeto de esta clase (al principio no existe). */
    private static ConexionBD instancia;

    /** La conexión compartida con la base de datos (se abre la primera vez que se pide). */
    private Connection conexion;

    /**
     * Constructor privado: impide crear objetos con new desde otras clases.
     */
    private ConexionBD() {
    }

    /**
     * Devuelve el único objeto ConexionBD. Si todavía no existe, lo crea.
     *
     * @return el único objeto ConexionBD del programa
     */
    public static ConexionBD getInstancia() {
        // Solo se crea el objeto la primera vez; después se reutiliza siempre el mismo
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    /**
     * Devuelve la conexión con la base de datos ConfiguracionBD.NOMBRE_BD.
     * Si todavía no está abierta (o se ha cerrado), la abre.
     *
     * @return la conexión abierta, o null si no se ha podido conectar
     */
    public Connection getConexion() {
        try {
            // Solo se conecta si no hay conexión o si se ha cerrado
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(ConfiguracionBD.URL_BD,
                        ConfiguracionBD.USUARIO, ConfiguracionBD.CONTRASENA);
            }
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos "
                    + ConfiguracionBD.NOMBRE_BD + ": " + e.getMessage());
            conexion = null;
        }
        return conexion;
    }

    /**
     * Cierra la conexión con la base de datos si está abierta.
     * Se llama una sola vez, al terminar el programa.
     */
    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexión con la base de datos: " + e.getMessage());
        }
        conexion = null;
    }
}
