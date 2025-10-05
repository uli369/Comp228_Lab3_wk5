package com.ua.week5;

public class SavingsAccount_UA extends BankAccount_UA {
    public SavingsAccount_UA(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        double remaining = getBalance() - amount;
        if (remaining < 50) {
            throw new IllegalArgumentException("Withdrawal denied: balance would drop below $50");
        }
        super.withdraw(amount);
    }
}
