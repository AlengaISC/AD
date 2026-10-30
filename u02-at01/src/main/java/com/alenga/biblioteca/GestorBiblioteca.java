package com.alenga.biblioteca;

import java.sql.SQLException;

/**
 * GestorBiblioteca | Permite hacer gestiones en biblioteca.
 */
public class GestorBiblioteca {

    public static boolean crearBaseDatos(boolean borrarSiExiste) {

        if (borrarSiExiste) {
            try {
                ConfiguracionBD.getConnection().createStatement().execute("DROP DATABASE IF EXISTS " + ConfiguracionBD.DB_NAME);
            } catch (Exception e) {
                System.err.println("Ha ocurrido un error al intentar droppear la base de datos biblioteca");
            }
        }

        try {
            ConfiguracionBD.getConnection().createStatement().execute("CREATE DATABASE IF NOT EXISTS " + ConfiguracionBD.DB_NAME);

        } catch (SQLException e) {
            System.err.println("Ha ocurrido un error al intentar crear la base de datos biblioteca");
        }

        return false;
    }
}
