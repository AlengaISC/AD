package com.alenga;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Ejercicio: definir la estructura de la base de datos creando la tabla
 * EMPLEADOS mediante una sentencia DDL (CREATE TABLE).
 */
public class CrearTablaEmpleados {

    private static final String URL_BD = "jdbc:mysql://localhost:3306/empresa";
    private static final String USUARIO = "dam";
    private static final String CONTRASENA = "dam_2026";

    public static void main(String[] args) {

        clear();

        // IF NOT EXISTS evita el error si la tabla ya existe (por ejemplo, porque
        // la ha creado el script de inicio del entorno o se ejecuta dos veces)
        String sqlCrearTabla = "CREATE TABLE IF NOT EXISTS EMPLEADOS (" +
                " id INT PRIMARY KEY AUTO_INCREMENT, " +
                " nombre VARCHAR(100) NOT NULL, " +
                " puesto VARCHAR(50), " +
                " salario DECIMAL(10,2) NOT NULL DEFAULT 0, " +
                " id_departamento INT" +
                ")";

        // Statement y Connection se cierran automáticamente (CA2.i)
        try (Connection conexion = DriverManager.getConnection(URL_BD, USUARIO, CONTRASENA);
                Statement sentencia = conexion.createStatement()) {

            sentencia.execute(sqlCrearTabla);
            System.out.println("Tabla EMPLEADOS creada (o ya existente).");

            ResultSet rs = conexion.createStatement().executeQuery("SELECT id, nombre FROM EMPLEADOS");

            while (rs.next()) {
                System.out.println("Departamento " + rs.getInt("id") + ": " + rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.err.println("Error al crear la tabla: " + e.getMessage());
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