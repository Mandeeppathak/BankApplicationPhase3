package src.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class PersistenceUtil {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("bankingAppPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
