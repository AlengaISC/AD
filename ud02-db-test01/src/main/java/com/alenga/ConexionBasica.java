package com.alenga;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBasica {

    private static final String URL_BD = "jdbc:mysql://localhost:3306/empresa";
    private static final String USUARIO = "dam";
    private static final String CONTRASENA = "dam_2026";

    public static void main(String[] args) {
        clear();
        try (Connection conexion = DriverManager.getConnection(URL_BD, USUARIO, CONTRASENA)) {

            DatabaseMetaData meta = conexion.getMetaData();
            System.out.println("Conexión establecida con " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());

        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
            System.err.println("Código de error SQL: " + e.getErrorCode());
        }
    }

    /**
     * Clears the console (vscode)
     */
    public static void clear() {
        // [----CLEAR CONSOLE----]
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
        // [----CLEAR CONSOLE----]
    }
}