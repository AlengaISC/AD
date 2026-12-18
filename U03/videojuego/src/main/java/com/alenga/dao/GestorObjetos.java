package com.alenga.dao;

import java.util.ArrayList;
import java.util.List;

import com.alenga.modelo.Objeto;
import com.alenga.modelo.TipoObjeto;
import com.alenga.util.JPAUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceException;

/**
 * GestorObjetos
 * 
 * @author Alén Coira Figueira
 */
public class GestorObjetos {

    public boolean registrarObjetos(List<Objeto> objetos) {
        boolean correcto = false;

        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            try {
                for (Objeto objeto : objetos) {
                    em.persist(objeto);
                }
                tx.commit();
                correcto = true;

            } catch (RuntimeException e) {
                if (tx.isActive()) { // no se guarda ningún objeto de la lista
                    tx.rollback();
                }
                System.out.println("Error al registrar los objetos, se deshacen los cambios: " + e.getMessage());
            }

        } catch (PersistenceException e) {
            System.out.println("Error de acceso a la base de datos: " + e.getMessage());

        }

        return correcto;
    }

    public Objeto buscarObjetoPorNombre(String nombre) {
        Objeto resultado = null;

        try (EntityManager em = JPAUtil.getEntityManager()) {
            resultado = em.createQuery("SELECT o FROM Objeto o WHERE o.nombre = :nombre", Objeto.class).setParameter("nombre", nombre).getSingleResult();
        } catch (NoResultException e) {
            resultado = null; // No es un error
        } catch (PersistenceException e) {
            System.out.println("Error de acceso a la base de datos: " + e.getMessage());
        }

        return resultado;
    }

    public List<Objeto> obtenerObjetosPorTipo(TipoObjeto tipo) {
        List<Objeto> resultado = new ArrayList<>();

        try (EntityManager em = JPAUtil.getEntityManager()) {
            resultado = em.createQuery("SELECT o FROM Objeto o WHERE o.tipo = :tipo ORDER BY o.nombre", Objeto.class).setParameter("tipo", tipo).getResultList();
        } catch (NoResultException e) {
            resultado = null; // No es un error
        } catch (PersistenceException e) {
            System.out.println("Error de acceso a la base de datos: " + e.getMessage());
        }

        return resultado;
    }
}
