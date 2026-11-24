package com.example.dao;

import com.example.modelo.Empleado;
import com.example.util.HibernateUtil;
import java.math.BigDecimal;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/** Implementación del DAO con la API NATIVA de Hibernate (Session). */
/*
 * TODO: Implementa la interfaz EmpleadoDAO con la API nativa (Session). Los métodos que
 *       modifican datos usan la plantilla de transacción del apartado 12.1. Apartado 13.2.
 */
public class EmpleadoDAOHibernate implements EmpleadoDAO {

    private final SessionFactory sf = HibernateUtil.getSessionFactory();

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
