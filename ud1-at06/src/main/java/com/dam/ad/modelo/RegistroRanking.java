package com.dam.ad.modelo;

public class RegistroRanking {
    private String jugador;
    private int movimientos;
    private String mapa;

    public RegistroRanking(String jugador, int movimientos, String mapa) {
        setJugador(jugador);
        setMovimientos(movimientos);
        setMapa(mapa);
    }

    public String getJugador() {
        return jugador;
    }

    private void setJugador(String jugador) {
        this.jugador = jugador;
    }

    public int getMovimientos() {
        return movimientos;
    }

    private void setMovimientos(int movimientos) {
        this.movimientos = movimientos;
    }

    public String getMapa() {
        return mapa;
    }

    private void setMapa(String mapa) {
        this.mapa = mapa;
    }

}
