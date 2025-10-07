package src;

import src.services.BankManager;
import src.models.Account;

public class Main {
    public static void main(String[] args) {
        BankManager manager = new BankManager();
        manager.createAccount("John Doe", 5000);
        manager.deposit(1, 2000);
        manager.withdraw(1, 1000);
        manager.showAccountDetails(1);
    }
}
