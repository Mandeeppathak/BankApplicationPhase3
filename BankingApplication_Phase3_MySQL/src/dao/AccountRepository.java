package src.dao;

import src.models.Account;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class AccountRepository {
    private EntityManager em;

    public AccountRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Account account) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(account);
        tx.commit();
    }

    public Account find(int id) {
        return em.find(Account.class, id);
    }

    public List<Account> findAll() {
        return em.createQuery("from Account", Account.class).getResultList();
    }
}
