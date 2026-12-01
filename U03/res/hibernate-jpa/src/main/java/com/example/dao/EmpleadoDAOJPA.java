package com.example.dao;

import com.example.modelo.Empleado;
import com.example.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.math.BigDecimal;
import java.util.List;

/** Implementación del DAO con la API ESTÁNDAR JPA (EntityManager). */
/*
 * TODO: Implementa la interfaz EmpleadoDAO con la API JPA (EntityManager). Los métodos que
 *       modifican datos usan la plantilla de transacción del apartado 12.1. Apartado 13.3.
 */
public class EmpleadoDAOJPA implements EmpleadoDAO {

    @Override
    public Integer insertar(Empleado empleado) {
        // TODO: implementar
        return null;
    }

    @Override
    public Empleado buscarPorId(int id) {
        // TODO: implementar
        return null;
    }

    @Override
    public List<Empleado> listarTodos() {
        // TODO: implementar
        return null;
    }

    @Override
    public List<Empleado> buscarPorDepartamento(String nombreDepartamento) {
        // TODO: implementar
        return null;
    }

    @Override
    public boolean actualizarSalario(int id, BigDecimal nuevoSalario) {
        // TODO: implementar
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        // TODO: implementar
        return false;
    }
}
