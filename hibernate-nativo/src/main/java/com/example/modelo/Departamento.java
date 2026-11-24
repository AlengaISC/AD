package com.example.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/*
 * TODO: Entidad de la tabla departamentos. Añade las anotaciones de mapeo (apartado 7.2) y
 *       la relación 1:N con Empleado, lado inverso con mappedBy (apartado 7.3).
 *       addEmpleado() y removeEmpleado() mantienen sincronizados los dos lados. toString()
 *       no debe incluir la lista de empleados.
 */
public class Departamento {

    private Integer id;

    private String nombre;

    private String localidad;

    private List<Empleado> empleados = new ArrayList<>();

    public Departamento() {
    } // obligatorio para Hibernate/JPA

    public Departamento(String nombre, String localidad) {
        // TODO: implementar
    }

    public void addEmpleado(Empleado empleado) {
        // TODO: implementar
    }

    public void removeEmpleado(Empleado empleado) {
        // TODO: implementar
    }

    public Integer getId() {
        /* TODO */ return null;
    }

    public String getNombre() {
        /* TODO */ return null;
    }

    public void setNombre(String nombre) {
        /* TODO */ }

    public String getLocalidad() {
        /* TODO */ return null;
    }

    public void setLocalidad(String localidad) {
        /* TODO */ }

    public List<Empleado> getEmpleados() {
        /* TODO */ return null;
    }

    @Override
    public String toString() {
        // TODO: implementar
        return null;
    }
}
