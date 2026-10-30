package com.dam.ad.modelo;

import java.util.ArrayList;

public class Partida {
    private String jugador;
    private String salaActual;
    private ArrayList<String> inventario;
    private int movimientos;

    public Partida(String jugador, String salaActual) {
        setJugador(jugador);
        setSalaActual(salaActual);
        setInventario(new ArrayList<String>());
        setMovimientos(0);
    }

    public String getJugador() {
        return jugador;
    }

    private void setJugador(String jugador) {
        this.jugador = jugador;
    }

    public String getSalaActual() {
        return salaActual;
    }

    private void setSalaActual(String salaActual) {
        this.salaActual = salaActual;
    }

    public ArrayList<String> getInventario() {
        return inventario;
    }

    private void setInventario(ArrayList<String> inventario) {
        this.inventario = inventario;
    }

    public int getMovimientos() {
        return movimientos;
    }

    private void setMovimientos(int movimientos) {
        this.movimientos = movimientos;
    }

    /**
     * Mover jugador de sala. Sumando un movimiento.
     * 
     * @param salaDestino {@code String} con la sala a la que se mueve el jugador.
     */
    public void moverse(String salaDestino) {
        this.setSalaActual(salaDestino);
        this.movimientos++;
    }

    @Override
    public String toString() {
        return "Jugador: " + this.jugador +
                "\nSala actual: " + this.salaActual +
                "\nInventario: " + this.inventario +
                "\nMovimientos: " + this.movimientos;
    }
}
