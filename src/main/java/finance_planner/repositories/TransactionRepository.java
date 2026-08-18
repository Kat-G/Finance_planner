package finance_planner.repositories;

import finance_planner.db.JpaUtil;
import finance_planner.model.Transaction;
import finance_planner.model.TransactionFilter;
import finance_planner.model.TransactionType;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;

@Repository
public class TransactionRepository {
    public Transaction create(Transaction transaction) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(transaction);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
        return transaction;
    }

    public Optional<Transaction> findById(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return Optional.ofNullable(em.find(Transaction.class, id));
        } finally {
            em.close();
        }
    }

    public List<Transaction> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Transaction t", Transaction.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void deleteById(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Transaction transaction = em.find(Transaction.class, id);
            if (transaction != null) {
                em.remove(transaction);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public List<Transaction> findTransactions(
            int accountId, TransactionFilter filter) {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            String jpql = """
                SELECT t
                FROM Transaction t
                WHERE t.account.id = :accountId
                AND (:type IS NULL OR t.type = :type)
                AND (:categoryId IS NULL OR t.category.id = :categoryId)
                AND (:from IS NULL OR t.date >= :from)
                AND (:to IS NULL OR t.date < :to)
                """;

            return em.createQuery(jpql, Transaction.class)
                    .setParameter("accountId", accountId)
                    .setParameter("type", filter.getType())
                    .setParameter("categoryId", filter.getCategoryId())
                    .setParameter("from", filter.getFrom())
                    .setParameter("to", filter.getTo())
                    .getResultList();

        } finally {
            em.close();
        }
    }
}