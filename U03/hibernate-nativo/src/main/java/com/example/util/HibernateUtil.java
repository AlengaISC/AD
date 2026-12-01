package com.example.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Singleton que crea UNA ÚNICA SessionFactory para toda la aplicación.
 * Crearla es costoso (lee la configuración, valida el mapeo...).
 */
public class HibernateUtil {

    private static SessionFactory sessionFactory;

    private HibernateUtil() { }      // nadie puede hacer new HibernateUtil()

    public static synchronized SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            sessionFactory = new Configuration()
                    .configure()     // lee src/main/resources/hibernate.cfg.xml
                    .buildSessionFactory();
        }
        return sessionFactory;
    }

    public static synchronized void cerrar() {
        if (sessionFactory != null && sessionFactory.isOpen()) {
            sessionFactory.close();
        }
    }
}
