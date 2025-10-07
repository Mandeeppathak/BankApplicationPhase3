package src.services;

import src.models.Account;
import src.dao.AccountRepository;
import src.dao.PersistenceUtil;
import jakarta.persistence.EntityManager;

public class BankManager {
    private EntityManager em = PersistenceUtil.getEntityManager();
    private AccountRepository repo = new AccountRepository(em);

    public void createAccount(String name, double balance) {
        Account acc = new Account(name, balance);
        repo.save(acc);
        System.out.println("Account created for " + name);
    }

    public void deposit(int id, double amount) {
        Account acc = repo.find(id);
        acc.setBalance(acc.getBalance() + amount);
        repo.save(acc);
        System.out.println(amount + " deposited to account ID: " + id);
    }

    public void withdraw(int id, double amount) {
        Account acc = repo.find(id);
        if (acc.getBalance() >= amount) {
            acc.setBalance(acc.getBalance() - amount);
            repo.save(acc);
            System.out.println(amount + " withdrawn from account ID: " + id);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void showAccountDetails(int id) {
        Account acc = repo.find(id);
        System.out.println("Account ID: " + acc.getId() + ", Name: " + acc.getHolderName() + ", Balance: " + acc.getBalance());
    }
}
