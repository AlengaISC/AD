package com.alenga;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Ejercicio: definir un esquema relacional completo (dos tablas
 * relacionadas mediante una clave foránea) usando sentencias DDL.
 * ¡Atención! Borra las tablas y, con ellas, todos sus datos.
 */
public class CrearEsquemaRelacional {

    private static final String URL_BD = "jdbc:mysql://localhost:3306/empresa";
    private static final String USUARIO = "dam";
    private static final String CONTRASENA = "dam_2026";

    public static void main(String[] args) {

        clear();

        try (Connection conexion = DriverManager.getConnection(URL_BD, USUARIO, CONTRASENA);
                Statement sentencia = conexion.createStatement()) {

            // El orden importa: primero se eliminan las tablas que dependen
            // de otras (EMPLEADOS depende de DEPARTAMENTOS por la FK)
            sentencia.execute("DROP TABLE IF EXISTS EMPLEADOS");
            sentencia.execute("DROP TABLE IF EXISTS DEPARTAMENTOS");

            sentencia.execute(
                    "CREATE TABLE DEPARTAMENTOS (" +
                            " id INT PRIMARY KEY AUTO_INCREMENT, " +
                            " nombre VARCHAR(80) NOT NULL UNIQUE" +
                            ")");

            sentencia.execute(
                    "CREATE TABLE EMPLEADOS (" +
                            " id INT PRIMARY KEY AUTO_INCREMENT, " +
                            " nombre VARCHAR(100) NOT NULL, " +
                            " puesto VARCHAR(50), " +
                            " salario DECIMAL(10,2) NOT NULL DEFAULT 0, " +
                            " id_departamento INT, " +
                            " CONSTRAINT fk_empleado_departamento " +
                            " FOREIGN KEY (id_departamento) " +
                            " REFERENCES DEPARTAMENTOS(id)" +
                            ")");

            // Datos iniciales de departamentos, necesarios para probar la FK
            sentencia.execute(
                    "INSERT INTO DEPARTAMENTOS (nombre) VALUES " +
                            "('Desarrollo'), ('Recursos Humanos'), ('Comercial')");

            System.out.println("Esquema relacional creado correctamente: "
                    + "DEPARTAMENTOS y EMPLEADOS.");

        } catch (SQLException e) {
            System.err.println("Error al crear el esquema: " + e.getMessage());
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