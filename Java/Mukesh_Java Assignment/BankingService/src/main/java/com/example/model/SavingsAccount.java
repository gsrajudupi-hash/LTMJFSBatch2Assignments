package com.example.model;

public final class SavingsAccount extends BankAccount{

    public SavingsAccount(long accountNumber, int customerId, double balance) {
        super(accountNumber, customerId, "SAVINGS", balance);
    }

    @Override
    public double getMinimumBalance() {
        return 1000;
    }
}
