package com.alenga.controlador;

import java.util.ArrayList;
import java.util.List;

import com.alenga.conexion.ConexionBD;
import com.alenga.dao.GestorBiblioteca;
import com.alenga.dao.GestorLibros;
import com.alenga.modelo.Libro;
import com.alenga.vista.VistaConsola;

public class ControladorBiblioteca {
    private VistaConsola vistaConsola;
    private GestorBiblioteca gestorBiblioteca;
    private GestorLibros gestorLibros;

    public ControladorBiblioteca(VistaConsola vista, GestorBiblioteca gestorBiblioteca, GestorLibros gestorLibros) {
        this.vistaConsola = vista;
        this.gestorBiblioteca = gestorBiblioteca;
        this.gestorLibros = gestorLibros;
    }

    public void ejecutarPruebas() {
        // Libro 1[cite: 15]
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "978-84-0000-001-1");

        // Libro 2[cite: 15]
        Libro libro2 = new Libro("Rayuela", "Julio Cortázar", 1963, "978-84-0000-002-2");

        // Libro 3[cite: 15]
        Libro libro3 = new Libro("La casa de los espíritus", "Isabel Allende", 1982, "978-84-0000-003-3");

        // Libro 4[cite: 15]
        Libro libro4 = new Libro("Eva Luna", "Isabel Allende", 1987, "978-84-0000-004-4");

        // Libro 5[cite: 15]
        Libro libro5 = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "978-84-0000-005-5");

        // Libro 6[cite: 15]
        Libro libro6 = new Libro("Os eidos", "Uxío Novoneyra", 1955, "978-84-0000-006-6");

        gestorBiblioteca.crearBaseDatos(true);
        gestorLibros.crearTablaLibros();

        gestorLibros.insertarLibro(libro1);

        List<Libro> loteLibros = List.of(libro2, libro3, libro4, libro5, libro6);
        gestorLibros.insertarLibros(loteLibros);

        gestorLibros.insertarLibro(libro1);

        gestorLibros.modificarTitulo("978-84-0000-002-2", "Rayuela (edición conmemorativa)");

        gestorLibros.modificarTitulo("999-99-9999-999-9", "Libro no existente");

        gestorLibros.modificarAutor("978-84-0000-001-1", "G. García Márquez");

        gestorLibros.modificarAnioPublicacion("978-84-0000-006-6", 1956);

        gestorLibros.eliminarLibro("978-84-0000-004-4");

        gestorLibros.eliminarLibrosAnterioresA(1900);

        gestorLibros.vaciarTablaLibros();

        ConexionBD.getInstance().closeConnection();
    }

    private List<Libro> crearLibrosDePrueba() {
        List<Libro> libros;

        // TODO
    }
}
