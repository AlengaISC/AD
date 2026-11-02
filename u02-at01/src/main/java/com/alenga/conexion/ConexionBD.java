package com.alenga.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión con la base de datos de la biblioteca usando el patrón SINGLETON.
 *
 * El patrón Singleton garantiza que de esta clase solo existe UN objeto en
 * todo el programa. Así todos los DAO comparten la misma conexión y no se
 * abre una conexión nueva cada vez que se hace una operación.
 *
 * Cómo se consigue:
 * 1. El constructor es privado: nadie puede hacer new ConexionBD() desde fuera.
 * 2. Un atributo static guarda el único objeto.
 * 3. El método static getInstancia() crea el objeto la primera vez y
 * las siguientes veces devuelve siempre el mismo.
 *
 * Uso:
 * - Conexión compartida con la BD: ConexionBD.getInstancia().getConexion();
 * - Conexión nueva con el servidor (para crear la BD): ConexionBD.getInstancia().getConexionServer();
 *
 * @author Cris Puga
 */
public final class ConexionBD {

    /** El único objeto de esta clase (al principio no existe). */
    private static ConexionBD instance;

    /** La conexión compartida con la base de datos (se abre la primera vez que se pide). */
    private Connection connection;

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
    public static ConexionBD getInstance() {
        // Solo se crea el objeto la primera vez; después se reutiliza siempre el mismo
        if (instance == null) {
            instance = new ConexionBD();
        }
        return instance;
    }

    /**
     * Devuelve la conexión con la base de datos ConfiguracionBD.NOMBRE_BD.
     * Si todavía no está abierta (o se ha cerrado), la abre.
     *
     * @return la conexión abierta, o null si no se ha podido conectar
     */
    public Connection getConnection() {
        try {
            // Solo se conecta si no hay conexión o si se ha cerrado
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(ConfiguracionBD.SERVER_URL,
                        ConfiguracionBD.USER, ConfiguracionBD.PASSWORD);
            }
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos "
                    + ConfiguracionBD.DB_NAME + ": " + e.getMessage());
            connection = null;
        }
        return connection;
    }

    /**
     * Abre una conexión NUEVA con el servidor MySQL, SIN base de datos.
     * Se usa para crear o borrar la base de datos, que todavía puede no existir.
     * No es la conexión compartida: quien la pide debe cerrarla (con try-with-resources).
     *
     * @return la conexión abierta, o null si no se ha podido conectar
     */
    public Connection getConnectionServer() {
        Connection conexionServidor = null;
        try {
            conexionServidor = DriverManager.getConnection(ConfiguracionBD.SERVER_URL,
                    ConfiguracionBD.USER, ConfiguracionBD.PASSWORD);
        } catch (SQLException e) {
            System.out.println("Error al conectar con el servidor MySQL: " + e.getMessage());
        }
        return conexionServidor;
    }

    /**
     * Cierra la conexión con la base de datos si está abierta.
     * Se llama al terminar el programa.
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexión con la base de datos: " + e.getMessage());
        }
        connection = null;
    }
}
