package com.dam.ad.app;

import java.util.ArrayList;
import java.util.Scanner;

import com.dam.ad.juego.Motor;

/**
 * Main
 * 
 * @author Alén Coira Figueira
 */
public class AppAventura {

    public static void main(String[] args) {
        clear();
        boolean gameOver = false;
        Scanner sc = new Scanner(System.in);

        // Comprobaciones
        ArrayList<String> errores = Motor.validarMapa();
        if (!errores.isEmpty()) {
            gameOver = true;
            System.out.println("Se han encontrado los siguientes en el mapa.\n");
            for (String error : errores) {
                System.out.println(error);
            }
            System.out.println("\nEl juego no puede empezar");
        }

        // Empieza el juego solo si pasa las comprobaciones
        if (gameOver) {
            sc.close();
            return;
        }

        // Titulo
        String titulo = Motor.getTitulo();
        if (titulo == null) {
            clear();
            System.err.println("ERROR FATAL. No se pudo leer el título.");
            sc.close();
            return;
        }
        System.out.println("Título: " + titulo); // Mostrarlo por pantalla

        // Pedir nombre no-en-blanco
        System.out.print("Introduce tu nombre: ");
        String nombre = sc.nextLine();
        while (nombre.isBlank()) {
            System.out.println("\nEl nombre es obligatorio");
            System.out.print("Introduce tu nombre: ");
            nombre = sc.nextLine();
        }

        // Partida empieza
        Motor.crearPartida(nombre);
        clear();
        while (!gameOver) {
            // Leer input
            System.out.print("> ");
            String input = sc.nextLine().trim().toLowerCase();

            // Separar comando y ?argumento
            String[] partes = input.split(" ", 2);
            String command = partes[0];
            String arg = (partes.length > 1) ? partes[1] : "";

            // Ejecutar juego
            play(command, arg);
        }

        sc.close();
    }

    /**
     * Funciones del juego.
     * 
     * @param command Comando a ejecutar.
     * @param arg     Argumentos (1 max).
     */
    private static void play(String command, String arg) {
        switch (command) {
            case "mirar":
                System.out.print(Motor.mirar());
                break;

            case "ir":
                System.out.println(Motor.ir(arg));
                break;

            default:
                System.out.println("Orden no reconocida. Escribe 'ayuda' para ver todas las opciones.");
                break;
        }
    }

    /**
     * Limpia la consola en vscode
     */
    public static void clear() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }
}