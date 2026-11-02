package com.alenga.dao;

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

        if (borrarSiExiste) {
            try {
                ConexionBD.getInstance().getConnection().createStatement().execute("DROP DATABASE IF EXISTS " + ConfiguracionBD.DB_NAME);
            } catch (Exception e) {
                System.err.println("Ha ocurrido un error al intentar droppear la base de datos biblioteca");
            }
        }

        try {
            ConexionBD.getInstance().getConnection().createStatement().execute("CREATE DATABASE IF NOT EXISTS " + ConfiguracionBD.DB_NAME);

        } catch (SQLException e) {
            System.err.println("Ha ocurrido un error al intentar crear la base de datos biblioteca");
        }

        return false;
    }
}
