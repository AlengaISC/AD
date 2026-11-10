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

    /**
     * Ejecuta todas las funciones de prueba de la aplicación.
     */
    public void ejecutarPruebas() {
        // Preparación de los datos de prueba
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "978-84-0000-001-1");
        List<Libro> loteLibros = crearLibrosDePrueba();
        loteLibros.remove(0); // El lote son los libros 2 a 6

        // Secuencia de los 12 pasos
        crearBaseDatos(); // Paso 1
        crearTablaLibros(); // Paso 2
        insertarLibro(libro1); // Paso 3
        insertarLibros(loteLibros); // Paso 4
        insertarLibro(libro1); // Paso 5: Probamos ISBN repetido

        modificarTitulo("978-84-0000-002-2", "Rayuela (edición conmemorativa)"); // Paso 6
        modificarTitulo("999-99-9999-999-9", "Libro fantasma"); // Paso 7
        modificarAutor("978-84-0000-001-1", "G. García Márquez"); // Paso 8
        modificarAnioPublicacion("978-84-0000-006-6", 1956); // Paso 9

        eliminarLibro("978-84-0000-004-4"); // Paso 10
        eliminarLibrosAnterioresA(1900); // Paso 11

        // Parte B
        mostrarLibros("Todos los libros", gestorLibros.obtenerTodosLosLibros());
        mostrarLibros("Autor existente", gestorLibros.obtenerLibrosPorAutor("Isabel Allende"));
        mostrarLibros("Autor inexistente", gestorLibros.obtenerLibrosPorAutor("Juan ramón rallo"));
        mostrarLibros("Filtrado por año", gestorLibros.obtenerLibrosPosterioresA(1960));

        // Parte C: procedimiento almacenado
        crearProcedimientoContarLibros(); // C1
        contarLibrosDeAutor("Isabel Allende"); // C2: 1
        contarLibrosDeAutor("Autora inventada"); // C3: 0

        // Parte C: transacción
        // T1: devuelve 1
        sustituirLibro("978-84-0000-006-6",
                new Libro("Os eidos (edición ampliada)", "Uxío Novoneyra", 1956, "978-84-0000-007-7"));
        // T2: devuelve 0
        sustituirLibro("999-99-9999-999-9",
                new Libro("Libro fantasma", "Autora inventada", 2000, "978-84-0000-008-8"));
        // T3: devuelve -1
        sustituirLibro("978-84-0000-003-3",
                new Libro("La casa de los espíritus (bolsillo)", "Isabel Allende", 1982, "978-84-0000-001-1"));
        // T4: devuelve 1, T3 no lo ha borrado
        contarLibrosDeAutor("Isabel Allende");
        // T5: devuelve 0, T2 no lo ha insertado
        contarLibrosDeAutor("Autora inventada");

        vaciarTablaLibros(); // Paso 12
        ConexionBD.getInstance().closeConnection();
    }

    private List<Libro> crearLibrosDePrueba() {
        List<Libro> libros = new ArrayList<>();

        libros.add(new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "978-84-0000-001-1"));
        libros.add(new Libro("Rayuela", "Julio Cortázar", 1963, "978-84-0000-002-2"));
        libros.add(new Libro("La casa de los espíritus", "Isabel Allende", 1982, "978-84-0000-003-3"));
        libros.add(new Libro("Eva Luna", "Isabel Allende", 1987, "978-84-0000-004-4"));
        libros.add(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "978-84-0000-005-5"));
        libros.add(new Libro("Os eidos", "Uxío Novoneyra", 1955, "978-84-0000-006-6"));

        return libros;
    }

    private void crearBaseDatos() {
        boolean created = gestorBiblioteca.crearBaseDatos(true);

        if (created) {
            vistaConsola.mostrarMensaje("Se ha creado la base de datos correctamente.");
        } else {
            vistaConsola.mostrarMensaje("No se ha podido crear la base de datos.");
        }
    }

    private void crearTablaLibros() {
        boolean created = gestorLibros.crearTablaLibros();

        if (created) {
            vistaConsola.mostrarMensaje("Se ha creado la tabla de libros correctamente.");
        } else {
            vistaConsola.mostrarMensaje("No se ha podido crear la tabla de libros.");
        }
    }

    private void insertarLibro(Libro libro) {
        int modifiedLines = gestorLibros.insertarLibro(libro);

        if (!(modifiedLines == -1)) {
            vistaConsola.mostrarMensaje("Se ha insertado un libro.");
        } else {
            vistaConsola.mostrarMensaje("No se ha podido insertar un libro.");
        }
    }

    private void insertarLibros(List<Libro> libros) {
        int modifiedLines = gestorLibros.insertarLibros(libros);

        if (modifiedLines == libros.size()) {
            vistaConsola.mostrarMensaje("Se han insertado los libros del lote.");
        } else if (modifiedLines < libros.size() && modifiedLines >= 0) {
            vistaConsola.mostrarMensaje("Se han insertado " + modifiedLines + " de " + libros.size() + " libros del lote.");
        } else {
            vistaConsola.mostrarMensaje("No se ha podido insertar el lote.");
        }
    }

    private void modificarTitulo(String isbn, String nuevoTitulo) {
        int modifiedLines = gestorLibros.modificarTitulo(isbn, nuevoTitulo);

        if (modifiedLines == 1) {
            vistaConsola.mostrarMensaje("Se ha modificado el título del libro con ISBN: " + isbn + " correctamente.");
        } else if (modifiedLines == 0) {
            vistaConsola.mostrarMensaje("No se ha encontrado el libro con ISBN: " + isbn + " en la base de datos para ser modificado.");
        } else {
            vistaConsola.mostrarMensaje("Ha ocurrido un error al intentar modificar el título del libro con ISBN: " + isbn + ".");
        }
    }

    private void modificarAutor(String isbn, String nuevoAutor) {
        int modifiedLines = gestorLibros.modificarAutor(isbn, nuevoAutor);

        if (modifiedLines == 1) {
            vistaConsola.mostrarMensaje("Se ha modificado el autor del libro con ISBN: " + isbn + " correctamente.");
        } else if (modifiedLines == 0) {
            vistaConsola.mostrarMensaje("No se ha encontrado el libro con ISBN: " + isbn + " en la base de datos para ser modificado.");
        } else {
            vistaConsola.mostrarMensaje("Ha ocurrido un error al intentar modificar el autor del libro con ISBN: " + isbn + ".");
        }
    }

    private void modificarAnioPublicacion(String isbn, int nuevoAnioPublicacion) {
        int modifiedLines = gestorLibros.modificarAnioPublicacion(isbn, nuevoAnioPublicacion);

        if (modifiedLines == 1) {
            vistaConsola.mostrarMensaje("Se ha modificado el año de publicación del libro con ISBN: " + isbn + " correctamente.");
        } else if (modifiedLines == 0) {
            vistaConsola.mostrarMensaje("No se ha encontrado el libro con ISBN: " + isbn + " en la base de datos para ser modificado.");
        } else {
            vistaConsola.mostrarMensaje("Ha ocurrido un error al intentar modificar el año de publicación del libro con ISBN: " + isbn + ".");
        }
    }

    private void eliminarLibro(String isbn) {
        int modifiedLines = gestorLibros.eliminarLibro(isbn);

        if (modifiedLines == 1) {
            vistaConsola.mostrarMensaje("Se ha eliminado el libro con ISBN: " + isbn + " correctamente.");
        } else if (modifiedLines == 0) {
            vistaConsola.mostrarMensaje("No existe el libro con ISBN: " + isbn + " en la base de datos para ser eliminado.");
        } else {
            vistaConsola.mostrarMensaje("Ha ocurrido un error al intentar eliminar el libro con ISBN: " + isbn + ".");
        }
    }

    private void eliminarLibrosAnterioresA(int anio) {
        int modifiedLines = gestorLibros.eliminarLibrosAnterioresA(anio);

        if (modifiedLines >= 1) {
            vistaConsola.mostrarMensaje("Se han eliminado varios libros (" + modifiedLines + ") con años de publicación anteriores a " + anio + ".");
        } else if (modifiedLines == 0) {
            vistaConsola.mostrarMensaje("No existen libros con años de publicación anteriores a " + anio + " en la base de datos para ser eliminados.");
        } else {
            vistaConsola.mostrarMensaje("Ha ocurrido un error al intentar eliminar libros con años de publicación anteriores a " + anio + ".");
        }
    }

    private void vaciarTablaLibros() {
        int modifiedLines = gestorLibros.vaciarTablaLibros();

        if (modifiedLines >= 1) {
            vistaConsola.mostrarMensaje("Se ha vaciado la tabla de libros correctamente.");
        } else if (modifiedLines == 0) {
            vistaConsola.mostrarMensaje("No había ningún libro en la tabla para ser eliminado.");
        } else {
            vistaConsola.mostrarMensaje("Ha ocurrido un error al intentar vaciar la tabla libros");
        }
    }

    private void mostrarLibros(String titulo, List<Libro> libros) {
        if (libros.isEmpty()) {
            vistaConsola.mostrarMensaje("No hay libros en la base de datos que coincidan con la consulta realizada.");
        } else {
            vistaConsola.mostrarMensaje("--- " + titulo + " ---");
            for (Libro libro : libros) {
                vistaConsola.mostrarMensaje(libro.toString());
            }
        }
    }

    // Parte C

    /**
     * Crea el procedimiento y muestra si se ha creado correctamente.
     */
    private void crearProcedimientoContarLibros() {
        boolean creado = gestorLibros.crearProcedimientoContarLibros();

        if (creado) {
            vistaConsola.mostrarMensaje("Procedimiento contar_libros_autor creado.");
        } else {
            vistaConsola.mostrarMensaje("No se ha podido crear el procedimiento.");
        }
    }

    /**
     * Ejecuta el procedimiento y muestra los libros con el autor especificado.
     * 
     * @param autor Autor de los libros a contar.
     */
    private void contarLibrosDeAutor(String autor) {
        int total = gestorLibros.contarLibrosDeAutor(autor);

        if (total >= 0) {
            vistaConsola.mostrarMensaje("Libros de " + autor + ": " + total);
        } else {
            vistaConsola.mostrarMensaje("No se han podido contar los libros de " + autor + ".");
        }
    }

    /**
     * Parte C: sustituye un libro por otro en una transacción y muestra el resultado.
     *
     * @param isbnAntiguo ISBN del libro que se sustituye
     * @param libroNuevo  libro que ocupa su lugar
     */
    private void sustituirLibro(String isbnAntiguo, Libro libroNuevo) {
        int resultado = gestorLibros.sustituirLibro(isbnAntiguo, libroNuevo);
        if (resultado > 0) {
            vistaConsola.mostrarMensaje("Libro sustituido por: " + libroNuevo.getTitle());
        } else if (resultado == 0) {
            vistaConsola.mostrarMensaje("No existe ningún libro con el ISBN " + isbnAntiguo);
        } else {
            vistaConsola.mostrarMensaje("No se ha podido sustituir el libro.");
        }
    }

}
