package com.example.modelo;

import java.math.BigDecimal;

/*
 * TODO: Clase POJO SIN anotaciones: su mapeo se escribe en
 *       resources/com/example/modelo/Producto.hbm.xml (apartado 7.1).
 */
public class Producto {

    private Integer id;
    private String nombre;
    private BigDecimal precio;

    public Producto() { }

    public Producto(String nombre, BigDecimal precio) {
        // TODO: implementar
    }

    public Integer getId() { /* TODO */ return null; }
    public void setId(Integer id) { /* TODO */ }
    public String getNombre() { /* TODO */ return null; }
    public void setNombre(String nombre) { /* TODO */ }
    public BigDecimal getPrecio() { /* TODO */ return null; }
    public void setPrecio(BigDecimal precio) { /* TODO */ }

    @Override
    public String toString() {
        // TODO: implementar
        return null;
    }
}
