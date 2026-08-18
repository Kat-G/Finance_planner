package finance_planner.db;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("finance-planner");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
