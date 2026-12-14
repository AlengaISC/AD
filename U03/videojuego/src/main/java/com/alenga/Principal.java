package com.alenga;

// import com.alenga.dao.EmpleadoDAO;
// import com.alenga.dao.EmpleadoDAOJPA;
// import com.alenga.modelo.Empleado;
import com.alenga.util.JPAUtil;
// import java.math.BigDecimal;

import jakarta.persistence.EntityManager;

/*
 * TODO: Prueba el DAO: inserta un empleado, lista la plantilla, busca por departamento,
 *       actualiza el salario y elimina el empleado. Apartado 13.4.
 *
 */

/**
 * Principal
 * TODO: Prueba el DAO: inserta un empleado, lista la plantilla, busca por departamento,
 * actualiza el salario y elimina el empleado. Apartado 13.4.
 * 
 * @author Alén Coira Figueira
 */
public class Principal {

    public static void main(String[] args) {
        clear();
        System.out.println("Hello world!");

        try (EntityManager em = JPAUtil.getEntityManager()) {
            Long total = em.createQuery("SELECT COUNT(e) " + "FROM Empleado e", Long.class).getSingleResult();
            System.out.println("Conexión correcta. " + "Empleados en la BD: " + total);

        } catch (Exception e) {
            System.err.println("No se pudo conectar: " + e.getMessage());

        } finally {
            JPAUtil.getEntityManagerFactory();
            JPAUtil.cerrar();
        }
    }

    /**
     * Clears the console (vscode)
     */
    public static void clear() {
        // [----CLEAR CONSOLE----]
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
        // [----CLEAR CONSOLE----]
    }

}
