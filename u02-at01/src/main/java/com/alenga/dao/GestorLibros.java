package com.alenga.dao;

import java.sql.BatchUpdateException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.CallableStatement;
import java.sql.Types;

import com.alenga.conexion.ConexionBD;
import com.alenga.conexion.ConfiguracionBD;
import com.alenga.modelo.Libro;

public class GestorLibros {

    private static String TABLE_NAME = "libros";

    /** Sentencia para borrar el procedimiento si ya existía. */
    private static final String SQL_BORRAR_PROCEDIMIENTO = "DROP PROCEDURE IF EXISTS contar_libros_autor";

    /** Sentencia para crear el procedimiento. Desde JDBC no se usa DELIMITER: se envía entera. */
    private static final String SQL_CREAR_PROCEDIMIENTO = "CREATE PROCEDURE contar_libros_autor("
            + "IN p_autor VARCHAR(100), OUT p_total INT) "
            + "BEGIN "
            + "SELECT COUNT(*) INTO p_total FROM libros WHERE autor = p_autor; "
            + "END";

    /** Llamada al procedimiento con la sintaxis de JDBC: un ? por cada parámetro. */
    private static final String SQL_LLAMAR_PROCEDIMIENTO = "{call contar_libros_autor(?, ?)}";

    private static final String SQL_ELIMINAR = "DELETE FROM libros WHERE isbn = ?";
    private static final String SQL_INSERTAR = "INSERT INTO libros (titulo, autor, anio_publicacion, isbn) VALUES (?, ?, ?, ?)";

    /**
     * Crea la tabla de libros si no existe con id, titulo, autor, anio_publicacion y isbn.
     * 
     * @return Si la tabla ha sido creada correctamente o no.
     */
    public boolean crearTablaLibros() {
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
                System.out.println("Ha ocurrido un error al intentar crear la tabla libros:\n\t" + e.getMessage());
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
    public int insertarLibro(Libro libro) {
        int insertedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);
            try (PreparedStatement preparedStatement = connection
                    .prepareStatement("INSERT INTO libros (titulo, autor, anio_publicacion, isbn) VALUES (?, ?, ?, ?)")) {

                preparedStatement.setString(1, libro.getTitle());
                preparedStatement.setString(2, libro.getAuthor());
                preparedStatement.setInt(3, libro.getPublicationYear());
                preparedStatement.setString(4, libro.getIsbn());

                insertedLines = preparedStatement.executeUpdate();

            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Un libro con el mismo ISBN ya existe en la base de datos.");
        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error al intentar insertar un libro:\n\t" + e.getMessage());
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
    public int insertarLibros(List<Libro> libros) {
        int insertedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            String insertStatement = """
                    INSERT INTO libros (titulo, autor, anio_publicacion, isbn)
                    VALUES (?, ?, ?, ?)""";

            try (PreparedStatement preparedStatement = connection.prepareStatement(insertStatement)) {
                for (Libro libro : libros) {
                    preparedStatement.setString(1, libro.getTitle());
                    preparedStatement.setString(2, libro.getAuthor());
                    preparedStatement.setInt(3, libro.getPublicationYear());
                    preparedStatement.setString(4, libro.getIsbn());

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
            System.out.println("Ha ocurrido un error al intentar insertar un lote de libros:\n\t" + e.getMessage());
        }

        return insertedLines;
    }

    /**
     * Devuelve una List con todos los libros de la tabla en la base de datos.
     * 
     * @return List de objetos Libro conteniendo todos los libros de la tabla en la base de datos.
     */
    public List<Libro> obtenerTodosLosLibros() {
        List<Libro> libros = new ArrayList<>();
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            try (ResultSet resultSet = statement.executeQuery("SELECT id, titulo, autor, anio_publicacion, isbn FROM libros ORDER BY titulo")) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String titulo = resultSet.getString("titulo");
                    String autor = resultSet.getString("autor");
                    int anio_publicacion = resultSet.getInt("anio_publicacion");
                    String isbn = resultSet.getString("isbn");

                    libros.add(new Libro(id, titulo, autor, anio_publicacion, isbn));
                }
            }

        } catch (SQLException e) {
            System.out.println("Se ha producido un error al intentar obtener todos los libros de la base de datos.");
        }

        return libros;
    }

    /**
     * Devuelve una List con todos los libros de la tabla en la base de datos filtrados por autor.
     * 
     * @param autorFiltro Nombre del autor por el que filtrar.
     * 
     * @return List de objetos Libro conteniendo todos los libros de la tabla en la base de datos donde el autor coincide con el indicado por parámetro.
     */
    public List<Libro> obtenerLibrosPorAutor(String autorFiltro) {
        List<Libro> libros = new ArrayList<>();
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            String sql = "SELECT id, titulo, autor, anio_publicacion, isbn FROM libros WHERE autor = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, autorFiltro);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {

                    while (resultSet.next()) {
                        int id = resultSet.getInt("id");
                        String titulo = resultSet.getString("titulo");
                        String autor = resultSet.getString("autor");
                        int anio_publicacion = resultSet.getInt("anio_publicacion");
                        String isbn = resultSet.getString("isbn");

                        libros.add(new Libro(id, titulo, autor, anio_publicacion, isbn));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Se ha producido un error al intentar obtener todos los libros de la base de datos.");
        }

        return libros;
    }

    /**
     * Devuelve una List con todos los libros de la tabla en la base de datos con años de publicación posteriores al indicado.
     * 
     * 
     * @param anioFiltro Año de publicación por el que filtrar.
     * 
     * @return List de objetos Libro conteniendo todos los libros de la tabla en la base de datos donde el año de publicación es mayor estricto que el año indicado por parámetro.
     */
    public List<Libro> obtenerLibrosPosterioresA(int anioFiltro) {
        List<Libro> libros = new ArrayList<>();
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            String sql = "SELECT id, titulo, autor, anio_publicacion, isbn FROM libros WHERE anio_publicacion > ? ORDER BY anio_publicacion";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setInt(1, anioFiltro);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {

                    while (resultSet.next()) {
                        int id = resultSet.getInt("id");
                        String titulo = resultSet.getString("titulo");
                        String autor = resultSet.getString("autor");
                        int anio_publicacion = resultSet.getInt("anio_publicacion");
                        String isbn = resultSet.getString("isbn");

                        libros.add(new Libro(id, titulo, autor, anio_publicacion, isbn));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Se ha producido un error al intentar obtener todos los libros de la base de datos.");
        }

        return libros;
    }

    /**
     * Modifica el título de un libro en la base de datos.
     * 
     * @param isbn        ISBN del libro que se desea modificar.
     * @param nuevoTitulo Nuevo título.
     * 
     * @return Filas modificadas. 1 si el libro existe, 0 si no existe ningún libro con ese ISBN, y -1 si hay error.
     */
    public int modificarTitulo(String isbn, String nuevoTitulo) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            try (PreparedStatement preparedStatement = connection.prepareStatement("UPDATE libros SET titulo = ? WHERE isbn = ?")) {

                preparedStatement.setString(2, isbn);
                preparedStatement.setString(1, nuevoTitulo);

                modifiedLines = preparedStatement.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error al intentar cambiar el título de un libro:\n\t" + e.getMessage());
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
    public int modificarAutor(String isbn, String nuevoAutor) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            try (PreparedStatement preparedStatement = connection.prepareStatement("UPDATE libros SET autor = ? WHERE isbn = ?")) {
                preparedStatement.setString(2, isbn);
                preparedStatement.setString(1, nuevoAutor);

                modifiedLines = preparedStatement.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error al intentar cambiar el autor de un libro:\n\t" + e.getMessage());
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
    public int modificarAnioPublicacion(String isbn, int nuevoAnio) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            try (PreparedStatement preparedStatement = connection
                    .prepareStatement("UPDATE libros SET anio_publicacion = ? WHERE isbn = ?")) {

                preparedStatement.setString(2, isbn);
                preparedStatement.setInt(1, nuevoAnio);

                modifiedLines = preparedStatement.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error al intentar cambiar el año de publicación de un libro:\n\t" + e.getMessage());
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
    public int eliminarLibro(String isbn) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            try (PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM libros WHERE isbn = ?")) {

                preparedStatement.setString(1, isbn);

                modifiedLines = preparedStatement.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error al intentar eliminar un libro:\n\t" + e.getMessage());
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
    public int eliminarLibrosAnterioresA(int anio) {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            try (PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM libros WHERE anio_publicacion < ?")) {

                preparedStatement.setInt(1, anio);

                modifiedLines = preparedStatement.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error al intentar eliminar libros publicados antes de " + anio + ":\n\t" + e.getMessage());
        }

        return modifiedLines;
    }

    /**
     * Elimina todos los libros de la base de datos.
     * 
     * @return Filas modificadas. >=1 cada libro que se ha eliminado, 0 si no había ningún libro en la tabla, y -1 si hay
     *         error.
     */
    public int vaciarTablaLibros() {
        int modifiedLines = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        try (Statement statement = connection.createStatement()) {
            statement.execute("USE " + ConfiguracionBD.DB_NAME);

            try (PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM libros")) {

                modifiedLines = preparedStatement.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error al intentar vaciar la tabla libros:\n\t" + e.getMessage());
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

    // PARTE C
    // Fase 10

    /**
     * Crea el procedimiento para contar libros.
     * 
     * @return Si se ha creado correctamente el procedimiento.
     */
    public boolean crearProcedimientoContarLibros() {
        boolean creada = false;
        Connection connection = ConexionBD.getInstance().getConnection();

        if (connection != null) {
            try {
                // Establece el catálogo activo a nivel de JDBC
                connection.setCatalog(ConfiguracionBD.DB_NAME);

                try (Statement statement = connection.createStatement()) {
                    statement.executeUpdate(SQL_BORRAR_PROCEDIMIENTO);
                    statement.executeUpdate(SQL_CREAR_PROCEDIMIENTO);
                    creada = true;
                }
            } catch (SQLException e) {
                System.out.println("Error al crear el procedimiento: " + e.getMessage());
            }
        }

        return creada;
    }

    /**
     * Llama al procedimiento para contar libros.
     * 
     * @param autor Autor por el que filtrar los libros a contar.
     * @return Número de libros del autor determinado.
     */
    public int contarLibrosDeAutor(String autor) {
        int total = -1;
        Connection connection = ConexionBD.getInstance().getConnection();

        if (connection != null) {
            try {
                // Establece el catálogo activo para que prepareCall encuentre los metadatos OUT
                connection.setCatalog(ConfiguracionBD.DB_NAME);

                try (CallableStatement callableStatement = connection.prepareCall(SQL_LLAMAR_PROCEDIMIENTO)) {
                    callableStatement.setString(1, autor);
                    callableStatement.registerOutParameter(2, Types.INTEGER);

                    callableStatement.execute();

                    total = callableStatement.getInt(2);
                }
            } catch (SQLException e) {
                System.out.println("Error al llamar al procedimiento: " + e.getMessage());
            }
        }

        return total;
    }

    // Fase 11

    /**
     * Deshace los cambios de la transacción en curso. Tiene su propio try-catch porque rollback() también puede lanzar SQLException y las normas prohíben throws.
     *
     * @param conexion conexión de la transacción
     */
    private void deshacerCambios(Connection conexion) {
        try {
            conexion.rollback();
        } catch (SQLException e) {
            System.out.println("Error al deshacer los cambios: " + e.getMessage());
        }
    }

    /**
     * Vuelve a activar el auto-commit de la conexión compartida.
     *
     * @param conexion conexión de la transacción
     */
    private void restaurarAutoCommit(Connection conexion) {
        try {
            conexion.setAutoCommit(true);
        } catch (SQLException e) {
            System.out.println("Error al restaurar el auto-commit: " + e.getMessage());
        }
    }

    // Fase 11.4

    public int sustituirLibro(String isbnAntiguo, Libro libroNuevo) {
        int resultado = -1;
        Connection conexion = ConexionBD.getInstance().getConnection();

        if (conexion != null) {
            try (PreparedStatement borrar = conexion.prepareStatement(SQL_ELIMINAR);
                    PreparedStatement insertar = conexion.prepareStatement(SQL_INSERTAR)) {
                conexion.setAutoCommit(false);
                borrar.setString(1, isbnAntiguo);
                int filasBorradas = borrar.executeUpdate();

                if (filasBorradas == 1) {
                    insertar.setString(1, libroNuevo.getTitle());
                    insertar.setString(2, libroNuevo.getAuthor());
                    insertar.setInt(3, libroNuevo.getPublicationYear());
                    insertar.setString(4, libroNuevo.getIsbn());
                    insertar.executeUpdate();
                    conexion.commit();
                    resultado = 1;
                } else {
                    conexion.rollback();
                    resultado = 0;
                }

            } catch (SQLException e) {
                System.out.println("Error al sustituir el libro, se deshacen los cambios: " + e.getMessage());
                deshacerCambios(conexion);
            } finally {
                restaurarAutoCommit(conexion);
            }
        }
        return resultado;
    }
}
