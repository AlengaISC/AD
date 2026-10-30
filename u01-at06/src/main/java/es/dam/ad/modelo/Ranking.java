package com.dam.ad.modelo;

import java.util.ArrayList;

public class Ranking {
    private ArrayList<RegistroRanking> registros;

    public Ranking(ArrayList<RegistroRanking> registros) {
        this.registros = registros;
    }

    public ArrayList<RegistroRanking> getRegistros() {
        return registros;
    }

    public void setRegistros(ArrayList<RegistroRanking> registros) {
        this.registros = registros;
    }

    @Override
    public String toString() {
        return "Registros: " + this.registros;
    }

}
