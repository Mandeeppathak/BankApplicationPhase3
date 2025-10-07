package src.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "savings_accounts")
public class SavingsAccount extends Account {
    private double interestRate = 0.03;

    public SavingsAccount() {}
    public SavingsAccount(String holderName, double balance) {
        super(holderName, balance);
    }

    public double getInterestRate() { return interestRate; }
}
