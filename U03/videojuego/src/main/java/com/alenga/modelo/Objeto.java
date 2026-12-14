package com.alenga.modelo;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

/**
 * Objeto
 * 
 * @author Alén Coira Figueira
 */
@Entity
@Table(name = "objetos")
public class Objeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 60, nullable = false, unique = true)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name = "arma", length = 10, nullable = false)
    private TipoObjeto tipo;

    @Column(precision = 5, scale = 2)
    private BigDecimal peso;

    private int precio;

    @Lob
    private String descipcion;

    protected Objeto() {}

    public Objeto(String nombre, TipoObjeto tipo, BigDecimal peso, int precio, String descipcion) {
        this.id = null;
        this.nombre = nombre;
        this.tipo = tipo;
        this.peso = peso;
        this.precio = precio;
        this.descipcion = descipcion;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoObjeto getTipo() {
        return tipo;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public int getPrecio() {
        return precio;
    }

    public String getDescipcion() {
        return descipcion;
    }

    @Override
    public String toString() {
        return this.id + " | " + this.nombre + " | " + this.tipo + " | " + this.precio;
    }
}
