package com.alenga;

import java.util.List;

import com.alenga.dao.GestorBiblioteca;
import com.alenga.dao.GestorLibros;
import com.alenga.modelo.Libro;

public class Main {
    public static void main(String[] args) {
        clear();
        // System.out.println("Hello world!");

        // Libro rayuela = new Libro(2, "Rayuela", "Julio Cortázar", 1963, "978-84-0000-002-2");
        // System.out.println(rayuela);

        // System.out.print("[Main] Creando base de datos... ");
        // System.out.println(GestorBiblioteca.crearBaseDatos(true));

        // System.out.print("[Main] Creando base de datos... ");
        // System.out.println(GestorBiblioteca.crearBaseDatos(true));
        // System.out.print("[Main] Creando tabla libro... ");
        // System.out.println(GestorLibros.crearTablaLibros());

        // // System.out.println("Intentando insertar libro...");
        // // System.out.println("Líneas modificadas: " + GestorLibros.insertarLibro(rayuela));

        // System.out.println("[Main] Intentando insertar 2 libros...");
        // System.out.println("[Main] Líneas modificadas: " + GestorLibros.insertarLibros(List.of(rayuela, rayuela)));
        // System.out.println("[Main] Intentando insertar 2 libros...");
        // System.out.println("[Main] Líneas modificadas: " + GestorLibros.insertarLibros(List.of(rayuela, rayuela)));

        // System.out.println("[Main] Modificando título...");
        // System.out.println("[Main] Líneas modificadas: " + GestorLibros.modificarTitulo("978-84-0000-002-2", "Juan Rallo's
        // Mem"));
        // System.out.println("[Main] Modificando autor...");
        // System.out.println("[Main] Líneas modificadas: " + GestorLibros.modificarAutor("978-84-0000-002-2", "Juan Rallo"));
        // System.out.println("[Main] Modificando año de publicación...");
        // System.out.println("[Main] Líneas modificadas: " + GestorLibros.modificarAnioPublicacion("978-84-0000-002-2", 2017));

        // // System.out.println("[Main] Eliminando libro...");
        // // System.out.println("[Main] Líneas modificadas: " + GestorLibros.eliminarLibro("978-84-0000-002-2"));
        // System.out.println("[Main] Eliminando libros de antes de 2017...");
        // System.out.println("[Main] Líneas modificadas: " + GestorLibros.eliminarLibrosAnterioresA(2017));
        // System.out.println("[Main] Eliminando todos los libros...");
        // System.out.println("[Main] Líneas modificadas: " + GestorLibros.vaciarTablaLibros());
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