package com.alenga.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.alenga.conexion.ConexionBD;
import com.alenga.conexion.ConfiguracionBD;

/**
 * GestorBiblioteca | Permite hacer gestiones en biblioteca.
 */
public class GestorBiblioteca {

    /**
     * Crea la base de datos si no existe. Permite borrarla si ya existe.
     * 
     * @param borrarSiExiste Si eliminar o no la base de datos dado caso que ya exista.
     * 
     * @return Si la ejecución ha finalizado con éxito.
     */
    public static boolean crearBaseDatos(boolean borrarSiExiste) {

        Connection connection = ConexionBD.getInstance().getConnection();
        boolean dbCreated;

        if (connection == null) { // Si no se pudo crear la conexión, devolver false.
            dbCreated = false;

        } else {
            try (connection) {
                if (borrarSiExiste) { // Borrar la base de datos si se pide.
                    connection.createStatement().executeUpdate("DROP DATABASE IF EXISTS " + ConfiguracionBD.DB_NAME);
                }

                if (!dbExists(connection)) { // Crear la base de datos.
                    connection.createStatement().executeUpdate("CREATE DATABASE IF NOT EXISTS " + ConfiguracionBD.DB_NAME);
                }

                dbCreated = dbExists(connection);

            } catch (SQLException e) { // La base de datos no se ha podido crear, devolver false.
                System.err.println("Ha ocurrido un error al intentar droppear la base de datos biblioteca");
                dbCreated = false;
            }
        }

        return dbCreated;
    }

    /**
     * Comprueba si la base de datos existe.
     * 
     * @param connection Conexión a la base de datos.
     * 
     * @return Si la base de datos existe en el servidor.
     */
    private static boolean dbExists(Connection connection) {
        boolean existe = false;

        final String SQL_EXISTE_BD = "SELECT SCHEMA_NAME FROM information_schema.SCHEMATA WHERE SCHEMA_NAME = ?";

        try (PreparedStatement sentencia = connection.prepareStatement(SQL_EXISTE_BD)) {
            sentencia.setString(1, ConfiguracionBD.DB_NAME);

            try (ResultSet resultado = sentencia.executeQuery()) {
                // Si la consulta devuelve una fila, la base de datos existe
                existe = resultado.next();
            }
        } catch (SQLException e) {
            System.out.println("Error al comprobar si existe la base de datos "
                    + ConfiguracionBD.DB_NAME + ": " + e.getMessage());
        }
        return existe;
    }
}