package com.alenga.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Singleton que crea UNA ÚNICA EntityManagerFactory para toda la aplicación.
 * Es el equivalente JPA de HibernateUtil.
 * 
 * @author Alén Coira Figueira
 */
public class JPAUtil {

    private static EntityManagerFactory emf;

    private JPAUtil() {}

    public static synchronized EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            // "videojuegoPU" = nombre de la persistence-unit de persistence.xml
            emf = Persistence.createEntityManagerFactory("videojuegoPU");
        }
        return emf;
    }

    /** Atajo: cada llamada devuelve un EntityManager NUEVO. */
    public static EntityManager getEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static synchronized void cerrar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
