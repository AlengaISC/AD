package com.alenga.modelo;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

/**
 * Jugador
 * 
 * @author Alén Coira Figueira
 */
@Entity
@Table(name = "jugadores")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 20, nullable = false, unique = true)
    private String nick;

    @Column(length = 100, nullable = false, unique = true)
    private String email;

    @Column(name = "fecha_registro", nullable = false, updatable = false)
    private LocalDate fechaRegistro;

    private int monedas;

    @Transient
    private boolean conectado;

    protected Jugador() {}

    public Jugador(String nick, String email, LocalDate fechaRegistro, int monedas) {
        this.id = null;
        this.nick = nick;
        this.email = email;
        this.fechaRegistro = fechaRegistro;
        this.monedas = monedas;
    }

    public void setConectado(boolean conectado) {
        this.conectado = conectado;
    }

    public Integer getId() {
        return id;
    }

    public String getNick() {
        return nick;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public int getMonedas() {
        return monedas;
    }

    public boolean isConectado() {
        return conectado;
    }

    @Override
    public String toString() {
        return this.id + " | " + this.nick + " | " + this.email + " | " + this.fechaRegistro + " | " + this.monedas + " monedas | conectado " + this.conectado;
    }

}
