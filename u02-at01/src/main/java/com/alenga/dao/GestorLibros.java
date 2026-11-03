package com.alenga.dao;

import java.sql.BatchUpdateException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.alenga.conexion.ConexionBD;
import com.alenga.conexion.ConfiguracionBD;
import com.alenga.modelo.Libro;

public class GestorLibros {

    private static String TABLE_NAME = "libros";

    /**
     * Crea la tabla de libros si no existe con id, titulo, autor, anio_publicacion y isbn.
     * 
     * @return Si la tabla ha sido creada correctamente o no.
     */
    public static boolean crearTablaLibros() {
        boolean created;
        Connection connection = ConexionBD.getInstance().getConnection();

        if (connection != null) {
            try (Statement statement = connection.createStatement()) {
                statement.execute("USE " + ConfiguracionBD.DB_NAME);
                statement.executeUpdate(("""
                        CREATE TABLE IF NOT EXISTS %s (
                            id                  INT PRIMARY KEY AUTO_INCREMENT,
                            titulo              VARCHAR(150) NOT NULL,
                            autor               VARCHAR(100) NOT NULL,
                            anio_publicacion    SMALLINT NOT NULL,
                            isbn                VARCHAR(17) NOT NULL UNIQUE
                        )""").formatted(TABLE_NAME));

                created = tableExists(connection);
            } catch (Exception e) {
                System.err.println("Ha ocurrido un error al intentar crear la tabla libros:\n\t" + e.getMessage());
                created = false;
            }

        } else {
            created = false;
        }

        return created;
    }

    /**
     * Inserta en la tabla libros un libro.
     * 
     * @param libro Objeto modelo de tipo Libro a ser insertado en la tabla.
     * 
     * @return Número de lineas modificadas. -1 si se ha producido algún error.
     */
    public static int insertarLibro(Libro libro) {
        int insertedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);
            PreparedStatement preparedStatement = connection
                    .prepareStatement("""
                            INSERT INTO libros (id, titulo, autor, anio_publicacion, isbn)
                            VALUES (?, ?, ?, ?, ?);""");

            preparedStatement.setInt(1, libro.getId());
            preparedStatement.setString(2, libro.getTitle());
            preparedStatement.setString(3, libro.getAuthor());
            preparedStatement.setInt(4, libro.getPublicationYear());
            preparedStatement.setString(5, libro.getIsbn());

            insertedLines = preparedStatement.executeUpdate();
        } catch (Exception e) {
            System.err.println("Ha ocurrido un error al intentar crear la tabla libros:\n\t" + e.getMessage());
        }

        return insertedLines;
    }

    /**
     * Inserta en la tabla libros una lista de libros.
     * 
     * @param libros Lista con objetos modelo de Libro a ser insertados en la tabla.
     * 
     * @return Número de líneas modificadas. -1 si no se ha podido insertar ninguno.
     */
    public static int insertarLibros(List<Libro> libros) {
        int insertedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            String insertStatement = """
                    INSERT INTO libros (id, titulo, autor, anio_publicacion, isbn)
                    VALUES (?, ?, ?, ?, ?)""";

            try (PreparedStatement preparedStatement = connection.prepareStatement(insertStatement)) {

                System.out.println("[GestorLibros] Insertando " + libros.size() + " libros...");
                for (Libro libro : libros) {
                    preparedStatement.setInt(1, libro.getId());
                    preparedStatement.setString(2, libro.getTitle());
                    preparedStatement.setString(3, libro.getAuthor());
                    preparedStatement.setInt(4, libro.getPublicationYear());
                    preparedStatement.setString(5, libro.getIsbn());

                    preparedStatement.addBatch();
                }

                int[] responses = preparedStatement.executeBatch(); // Si algún statement falla, el programa lanza una BatchUpdateException
                                                                    // después de ejecutar todos los statemants.

                // Si todo se ejecuta correctamente, recontar las filas modificadas para devolverlas.
                insertedLines = 0;
                for (int response : responses) {
                    insertedLines += response;
                }

            } catch (BatchUpdateException e) { // Algún statement del batch ha fallado.
                insertedLines = 0;
                for (int updatedLines : e.getUpdateCounts()) { // updatedLines -> Filas actualizadas por cada ejecución del lote.
                    if (updatedLines > 0) {
                        insertedLines += updatedLines;
                    }
                }
                System.out.println("Error en el lote de libros: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.err.println("Ha ocurrido un error al intentar crear la tabla libros:\n\t" + e.getMessage());
        }

        return insertedLines;
    }

    /**
     * Modifica el título de un libro en la base de datos.
     * 
     * @param isbn        ISBN del libro que se desea modificar.
     * @param nuevoTitulo Nuevo título.
     * 
     * @return Filas modificadas. 1 si el libro existe, 0 si no existe ningún libro con ese ISBN, y -1 si hay error.
     */
    public static int modificarTitulo(String isbn, String nuevoTitulo) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE libros SET titulo = ? WHERE isbn = ?");

            preparedStatement.setString(2, isbn);
            preparedStatement.setString(1, nuevoTitulo);

            modifiedLines = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Ha ocurrido un error al intentar cambiar el título:\n\t" + e.getMessage());
        }

        return modifiedLines;
    }

    /**
     * Modifica el autor de un libro en la base de datos.
     * 
     * @param isbn        ISBN del libro que se desea modificar.
     * @param nuevoTitulo Nuevo autor.
     * 
     * @return Filas modificadas. 1 si el libro existe, 0 si no existe ningún libro con ese ISBN, y -1 si hay error.
     */
    public static int modificarAutor(String isbn, String nuevoAutor) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE libros SET autor = ? WHERE isbn = ?");

            preparedStatement.setString(2, isbn);
            preparedStatement.setString(1, nuevoAutor);

            modifiedLines = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Ha ocurrido un error al intentar cambiar el título:\n\t" + e.getMessage());
        }

        return modifiedLines;
    }

    /**
     * Modifica el año de publicación de un libro en la base de datos.
     * 
     * @param isbn      ISBN del libro que se desea modificar.
     * @param nuevoAnio Nuevo año de publicación.
     * 
     * @return Filas modificadas. 1 si el libro existe, 0 si no existe ningún libro con ese ISBN, y -1 si hay error.
     */
    public static int modificarAnioPublicacion(String isbn, int nuevoAnio) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE libros SET anio_publicacion = ? WHERE isbn = ?");

            preparedStatement.setString(2, isbn);
            preparedStatement.setInt(1, nuevoAnio);

            modifiedLines = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Ha ocurrido un error al intentar cambiar el título:\n\t" + e.getMessage());
        }

        return modifiedLines;
    }

    /**
     * Elimina un libro de la base de datos.
     * 
     * @param isbn ISBN del libro que se desea eliminar.
     * 
     * @return Filas modificadas. 1 si el libro se ha eliminado, 0 si no existe ningún libro con ese ISBN, y -1 si hay
     *         error.
     */
    public static int eliminarLibro(String isbn) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM libros WHERE isbn = ?");

            preparedStatement.setString(1, isbn);

            modifiedLines = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Ha ocurrido un error al intentar cambiar el título:\n\t" + e.getMessage());
        }

        return modifiedLines;
    }

    /**
     * Elimina los libros con año de publicación menor de la base de datos.
     * 
     * @param anio Año del que borrar libros publicados antes de.
     * 
     * @return Filas modificadas. >=1 si algún libro se ha eliminado, 0 si no existe ningún libro con ese ISBN, y -1 si hay
     *         error.
     */
    public static int eliminarLibrosAnterioresA(int anio) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM libros WHERE anio_publicacion < ?");

            preparedStatement.setInt(1, anio);

            modifiedLines = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Ha ocurrido un error al intentar cambiar el título:\n\t" + e.getMessage());
        }

        return modifiedLines;
    }

    /**
     * Elimina todos los libros de la base de datos.
     * 
     * @return Filas modificadas. >=1 cada libro que se ha eliminado, 0 si no había ningún libro en la tabla, y -1 si hay
     *         error.
     */
    public static int vaciarTablaLibros() {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM libros");

            modifiedLines = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Ha ocurrido un error al intentar cambiar el título:\n\t" + e.getMessage());
        }

        return modifiedLines;
    }

    /**
     * Comprueba si la tabla libros existe en la base de datos ConfiguracionBD.NOMBRE_BD.
     *
     * @param conexion conexión abierta con la base de datos
     * @return true si la tabla existe, false si no existe o si ha habido un error
     */
    private static boolean tableExists(Connection connection) {
        boolean existe = false;

        final String SQL_EXISTE_TABLA = "SELECT TABLE_NAME FROM information_schema.TABLES WHERE TABLE_SCHEMA = ? AND TABLE_NAME = ?";

        try (PreparedStatement sentencia = connection.prepareStatement(SQL_EXISTE_TABLA)) {
            sentencia.setString(1, ConfiguracionBD.DB_NAME);
            sentencia.setString(2, "libros");
            try (ResultSet resultado = sentencia.executeQuery()) {
                // Si la consulta devuelve una fila, la tabla existe
                existe = resultado.next();
            }
        } catch (SQLException e) {
            System.out.println("Error al comprobar si existe la tabla libros: " + e.getMessage());
        }
        return existe;
    }
}
