package com.example.dao;

import com.example.modelo.Empleado;
import java.math.BigDecimal;
import java.util.List;

/**
 * Operaciones de acceso a datos de Empleado.
 * La interfaz NO sabe si por debajo se usa Hibernate nativo o JPA.
 */
public interface EmpleadoDAO {
    Integer insertar(Empleado empleado);
    Empleado buscarPorId(int id);
    List<Empleado> listarTodos();
    List<Empleado> buscarPorDepartamento(String nombreDepartamento);
    boolean actualizarSalario(int id, BigDecimal nuevoSalario);
    boolean eliminar(int id);
}
