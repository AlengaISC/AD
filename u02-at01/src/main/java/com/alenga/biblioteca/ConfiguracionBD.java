package com.alenga.biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Datos de conexión con el servidor MySQL que se ejecuta en Docker.
 * Es la única clase en la que aparecen la URL, el usuario y la contraseña,
 * así que si algo cambia solo hay que tocarlo aquí.
 *
 * @author Alén Coira Figueira
 */
public final class ConfiguracionBD {

    public static final String DB_NAME = "biblioAlenCF";
    public static final String SERVER_URL = "jdbc:mysql://localhost:3306/";
    public static final String DB_URL = SERVER_URL + DB_NAME;
    public static final String USER = "dam";
    public static final String PASSWORD = "dam_2026";

    // /**
    // * Constructor privado: esta clase solo contiene constantes y no se instancia.
    // */
    // private ConfiguracionBD() {
    // }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(SERVER_URL + DB_NAME, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("ERROR conectando a Mysql coa Base de datos: " + DB_NAME + "\n" + e.getMessage());
            return null;
        }
    }

    public static Connection getConnectionServer() {
        try {
            return DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("ERROR conectando a MySql: " + e.getMessage());
            return null;
        }
    }
}
