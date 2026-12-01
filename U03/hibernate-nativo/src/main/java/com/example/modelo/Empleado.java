package com.example.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/*
 * TODO: Entidad de la tabla empleados (fechaAlta -> columna fecha_alta). Añade las
 *       anotaciones de mapeo (apartado 7.2) y la relación N:1 con Departamento, lado
 *       propietario, carga LAZY, columna id_departamento (apartado 7.3). toString() no debe
 *       incluir el departamento.
 */
public class Empleado {

    private Integer id;

    private String nombre;

    private String puesto;

    private BigDecimal salario;

    private LocalDate fechaAlta;

    private Departamento departamento;

    public Empleado() { }

    public Empleado(String nombre, String puesto, BigDecimal salario) {
        // TODO: implementar
    }

    public Integer getId() { /* TODO */ return null; }
    public String getNombre() { /* TODO */ return null; }
    public void setNombre(String nombre) { /* TODO */ }
    public String getPuesto() { /* TODO */ return null; }
    public void setPuesto(String puesto) { /* TODO */ }
    public BigDecimal getSalario() { /* TODO */ return null; }
    public void setSalario(BigDecimal salario) { /* TODO */ }
    public LocalDate getFechaAlta() { /* TODO */ return null; }
    public void setFechaAlta(LocalDate fechaAlta) { /* TODO */ }
    public Departamento getDepartamento() { /* TODO */ return null; }
    public void setDepartamento(Departamento d) { /* TODO */ }

    @Override
    public String toString() {
        // TODO: implementar
        return null;
    }
}
