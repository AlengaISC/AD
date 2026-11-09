package com.alenga;

import com.alenga.controlador.ControladorBiblioteca;
import com.alenga.dao.GestorBiblioteca;
import com.alenga.dao.GestorLibros;
import com.alenga.vista.VistaConsola;

public class Principal {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        GestorBiblioteca gestorBiblioteca = new GestorBiblioteca();
        GestorLibros gestorLibros = new GestorLibros();
        ControladorBiblioteca controlador = new ControladorBiblioteca(vista, gestorBiblioteca, gestorLibros);
        controlador.ejecutarPruebas();
    }
}
