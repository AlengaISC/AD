package com.alenga;

import com.alenga.dao.GestorBiblioteca;
import com.alenga.dao.GestorLibros;
import com.alenga.modelo.Libro;

public class Main {
    public static void main(String[] args) {
        clear();
        System.out.println("Hello world!");

        Libro rayuela = new Libro(2, "Rayuela", "Julio Cortázar", 1963, "978-84-0000-002-2");
        System.out.println(rayuela);

        GestorBiblioteca.crearBaseDatos(true);
        GestorBiblioteca.crearBaseDatos(true);
        GestorLibros.crearTablaLibros();

        System.out.println("Intentando insertar libro...");
        System.out.println("Líneas modificadas: " + GestorLibros.insertarLibro(rayuela));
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