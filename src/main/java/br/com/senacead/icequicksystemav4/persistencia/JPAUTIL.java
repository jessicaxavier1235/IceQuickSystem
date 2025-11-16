package br.com.senacead.icequicksystemav4.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Classe utilitária responsável por gerenciar o ciclo de vida do EntityManager
 * e da EntityManagerFactory.
 */
public class JPAUTIL {

    private static final String PERSISTENCE_UNIT = "IceQuickSystemPU";

    private static EntityManagerFactory factory;

    private JPAUTIL() {
    }

    public static EntityManager getEntityManager() {
        if (factory == null || !factory.isOpen()) {
            synchronized (JPAUTIL.class) {
                if (factory == null || !factory.isOpen()) {
                    factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
                }
            }
        }
        return factory.createEntityManager();
    }

    public static void closeEntityManager(EntityManager em) {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }

    public static void closeFactory() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }

}
