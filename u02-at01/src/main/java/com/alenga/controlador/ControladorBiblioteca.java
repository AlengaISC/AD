package com.alenga.controlador;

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
        Libro libro1 = new Libro("Libro", "Juan Rallo", 2016, "978-84-0000-002-0");
        Libro libro2 = new Libro("Libro Viejo", "Alguien", 1886, "978-84-0000-002-1");
    }
}
