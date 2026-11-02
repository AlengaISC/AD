package com.alenga.dao;

import java.sql.BatchUpdateException;
import java.sql.Connection;
import java.sql.PreparedStatement;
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

                created = true;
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
                    VALUES (?, ?, ?, ?, ?);""";

            try (PreparedStatement preparedStatement = connection.prepareStatement(insertStatement)) {
                for (Libro libro : libros) {
                    preparedStatement.setInt(1, libro.getId());
                    preparedStatement.setString(2, libro.getTitle());
                    preparedStatement.setString(3, libro.getAuthor());
                    preparedStatement.setInt(4, libro.getPublicationYear());
                    preparedStatement.setString(5, libro.getIsbn());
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
}
