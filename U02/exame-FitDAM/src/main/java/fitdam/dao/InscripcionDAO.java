package fitdam.dao;

import fitdam.conexion.ConexionBD;
import fitdam.modelo.Inscripcion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de la tabla inscripciones: contiene todo el SQL de esa tabla.
 * Los métodos no muestran mensajes para el usuario (solo en los catch):
 * devuelven un valor y el controlador decide qué mensaje se muestra.
 *
 * @author Alén Coira Figueira
 */
public class InscripcionDAO {

    /** Valor devuelto cuando ha habido un error de base de datos o no hay conexión. */
    public static final int ERROR_BD = -1;
    /** Valor devuelto cuando se incumple una restricción (no existe ningún socio con ese DNI). */
    public static final int ERROR_RESTRICCION = -2;

    /** Sentencia que crea la tabla inscripciones con su clave foránea hacia socios. YA HECHA. */
    private static final String SQL_CREAR_TABLA = "CREATE TABLE IF NOT EXISTS inscripciones ("
            + "id INT PRIMARY KEY AUTO_INCREMENT, "
            + "dni_socio VARCHAR(9) NOT NULL, "
            + "actividad VARCHAR(50) NOT NULL, "
            + "fecha_inscripcion DATE NOT NULL, "
            + "CONSTRAINT fk_inscripciones_socios FOREIGN KEY (dni_socio) REFERENCES socios (dni))";

    // Escribe aquí las demás sentencias SQL como constantes private static final String
    public static final String INSERT_INSCRIPCION = "INSERT INTO inscripciones VALUES (?, ?, ?, ?)";

    public static final String SELECT_INSCRIPCION = "SELECT FROM inscripciones WHERE inscripciones.dni = ? ORDER BY fecha_inscripcion";

    /**
     * Crea la tabla inscripciones si no existe ejecutando SQL_CREAR_TABLA,
     * con la clave foránea dni_socio hacia socios (dni).
     *
     * @return true si se ha ejecutado bien; false si ha habido un error
     */
    public boolean crearTablaInscripciones() {
        boolean correcto = false;
        Connection connection = ConexionBD.getInstancia().getConexion();

        try (Statement statement = connection.createStatement()) {
            statement.execute(SQL_CREAR_TABLA);
            correcto = true;
        } catch (SQLException e) {
            System.out.println("Se ha producido un error. " + e.getMessage());
        }

        return correcto;
    }

    /**
     * Inserta una inscripción. La fecha es un String aaaa-mm-dd: se pasa con setString
     * y MySQL la guarda como DATE.
     *
     * @param inscripcion
     *                        inscripción que se inserta
     * @return 1 si se ha insertado; ERROR_RESTRICCION si no existe ningún socio con ese DNI
     *         (clave foránea); ERROR_BD si ha habido otro error
     */
    public int insertarInscripcion(Inscripcion inscripcion) {
        int resultado = ERROR_BD;
        Connection connection = ConexionBD.getInstancia().getConexion();

        try (PreparedStatement pstmt = connection.prepareStatement(INSERT_INSCRIPCION)) {
            pstmt.setInt(1, inscripcion.getId());
            pstmt.setString(2, inscripcion.getDniSocio());
            pstmt.setString(3, inscripcion.getActividad());
            pstmt.setString(4, inscripcion.getFechaInscripcion());

            if (pstmt.executeUpdate() == -1) {
                resultado = ERROR_RESTRICCION;
            } else {
                resultado = 1;
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            resultado = ERROR_RESTRICCION;
        } catch (SQLException e) {
            System.out.println("Se ha producido un error. " + e.getMessage());
        }

        return resultado;
    }

    /**
     * Devuelve las inscripciones de un socio ordenadas por fecha_inscripcion.
     * La fecha se lee con getString (formato aaaa-mm-dd).
     *
     * @param dni
     *                DNI del socio
     * @return lista de inscripciones; vacía si no tiene o si ha habido un error
     */
    public List<Inscripcion> obtenerInscripcionesDeSocio(String dni) {
        List<Inscripcion> inscripciones = new ArrayList<>();
        Connection connection = ConexionBD.getInstancia().getConexion();

        try (PreparedStatement pstmt = connection.prepareStatement(INSERT_INSCRIPCION)) {
            pstmt.setString(1, dni);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                inscripciones.add(new Inscripcion(rs.getString(1), rs.getString(2), rs.getString(3)));
            }

        } catch (SQLException e) {
            System.out.println("Se ha producido un error. " + e.getMessage());
        }

        return inscripciones;
    }

}
