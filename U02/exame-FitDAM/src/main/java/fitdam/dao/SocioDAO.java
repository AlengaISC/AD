package fitdam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import fitdam.conexion.ConexionBD;
import fitdam.modelo.Socio;

/**
 * DAO de la tabla socios: contiene todo el SQL de esa tabla.
 * Los métodos no muestran mensajes para el usuario (solo en los catch):
 * devuelven un valor y el controlador decide qué mensaje se muestra.
 *
 * @author Alén Coira Figueira
 */
public class SocioDAO {

    /** Valor devuelto cuando ha habido un error de base de datos o no hay conexión. */
    public static final int ERROR_BD = -1;
    /** Valor devuelto cuando se incumple una restricción (DNI repetido o socio con inscripciones). */
    public static final int ERROR_RESTRICCION = -2;

    // Escribe aquí las sentencias SQL como constantes private static final String
    public static final String CREATE_TABLE = """
            CREATE TABLE IF NOT EXISTS socios (
                    id                  INT             PRIMARY KEY AUTO_INCREMENT,
                    dni                 VARCHAR(9)      NOT NULL UNIQUE,
                    nombre              VARCHAR(100)    NOT NULL,
                    anio_nacimiento     SMALLINT        NOT NULL,
                    cuota_mensual       DECIMAL(6, 2)   NOT NULL
                )""";

    public static final String INSERT_SOCIO = "INSERT INTO socios VALUES (?, ?, ?, ?, ?)";

    public static final String UPDATE_CUOTA = "UPDATE socios SET cuota_mensual = ? WHERE socios.dni  = ?";

    public static final String DELETE_SOCIO = "DELETE FROM socios WHERE socios.dni = ?";

    public static final String SELECT_SOCIOS = "SELECT * FROM socios ORDER BY socios.nombre";

    public static final String SELECT_SOCIO = "SELECT * FROM socios WHERE socios.dni = ?";

    /**
     * Crea la tabla socios si no existe (CREATE TABLE IF NOT EXISTS),
     * con los campos y restricciones del enunciado.
     *
     * @return true si se ha ejecutado bien; false si ha habido un error
     */
    public boolean crearTablaSocios() {
        boolean correcto = false;
        Connection connection = ConexionBD.getInstancia().getConexion();

        try (Statement statement = connection.createStatement()) {
            statement.execute(CREATE_TABLE);
            correcto = true;
        } catch (SQLException e) {
            System.out.println("No se pudo acceder a la tabla. " + e.getMessage());
        }

        return correcto;
    }

    /**
     * Inserta un socio. El id no se inserta: lo pone MySQL con AUTO_INCREMENT.
     *
     * @param socio
     *                  socio que se inserta
     * @return 1 si se ha insertado; ERROR_RESTRICCION si ya existe un socio con ese DNI;
     *         ERROR_BD si ha habido otro error
     */
    public int insertarSocio(Socio socio) {
        int resultado = ERROR_BD;
        Connection connection = ConexionBD.getInstancia().getConexion();

        try (PreparedStatement pstmt = connection.prepareStatement(INSERT_SOCIO)) {
            pstmt.setInt(1, socio.getId());
            pstmt.setString(2, socio.getDni());
            pstmt.setString(3, socio.getNombre());
            pstmt.setInt(4, socio.getAnioNacimiento());
            pstmt.setDouble(5, socio.getCuotaMensual());

            if (pstmt.executeUpdate() == -1) {
                resultado = ERROR_RESTRICCION;
            } else {
                resultado = 1;
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            resultado = ERROR_RESTRICCION;
        } catch (SQLException e) {
            System.out.println("No se pudo insertar el socio. " + e.getMessage());
        }

        return resultado;
    }

    /**
     * Modifica la cuota mensual del socio con ese DNI.
     *
     * @param dni
     *                       DNI del socio
     * @param nuevaCuota
     *                       nueva cuota mensual
     * @return 1 si se ha modificado; 0 si no existe ningún socio con ese DNI;
     *         ERROR_BD si ha habido un error
     */
    public int modificarCuotaMensual(String dni, double nuevaCuota) {
        int resultado = ERROR_BD;
        Connection connection = ConexionBD.getInstancia().getConexion();

        try (PreparedStatement pstmt = connection.prepareStatement(UPDATE_CUOTA)) {
            pstmt.setDouble(1, nuevaCuota);
            pstmt.setString(2, dni);

            resultado = pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("No se pudo modificar la cuota mensual del socio. " + e.getMessage());
        }

        return resultado;
    }

    /**
     * Elimina el socio con ese DNI.
     *
     * @param dni
     *                DNI del socio
     * @return 1 si se ha eliminado; 0 si no existe; ERROR_RESTRICCION si tiene inscripciones
     *         (clave foránea); ERROR_BD si ha habido otro error
     */
    public int eliminarSocio(String dni) {
        int resultado = ERROR_BD;
        Connection connection = ConexionBD.getInstancia().getConexion();

        try (PreparedStatement pstmt = connection.prepareStatement(DELETE_SOCIO)) {
            pstmt.setString(1, dni);

            resultado = pstmt.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            resultado = ERROR_RESTRICCION;
        } catch (SQLException e) {
            System.out.println("Se ha producido un error. " + e.getMessage());
        }

        return resultado;
    }

    /**
     * Devuelve todos los socios ordenados por nombre.
     *
     * @return lista de socios; vacía si no hay socios o si ha habido un error
     */
    public List<Socio> obtenerSocios() {
        List<Socio> socios = new ArrayList<>();
        Connection connection = ConexionBD.getInstancia().getConexion();

        try (PreparedStatement pstmt = connection.prepareStatement(SELECT_SOCIOS)) {
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                socios.add(new Socio(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getDouble(5)));
            }

        } catch (SQLException e) {
            System.out.println("Se ha producido un error. " + e.getMessage());
        }

        return socios;
    }

    /**
     * Busca un socio por su DNI.
     *
     * @param dni
     *                DNI que se busca
     * @return el socio encontrado; null si no existe o si ha habido un error
     */
    public Socio buscarPorDni(String dni) {
        Socio socio = null;
        Connection connection = ConexionBD.getInstancia().getConexion();

        try (PreparedStatement pstmt = connection.prepareStatement(SELECT_SOCIOS)) {
            pstmt.setString(1, dni);
            ResultSet rs = pstmt.executeQuery();

            socio = new Socio(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getDouble(5));

        } catch (SQLException e) {
            System.out.println("Se ha producido un error. " + e.getMessage());
        }

        return socio;
    }
}
