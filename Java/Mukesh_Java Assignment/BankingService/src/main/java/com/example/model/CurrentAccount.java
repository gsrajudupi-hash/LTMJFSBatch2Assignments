package com.example.model;

public final class CurrentAccount extends BankAccount{

    public CurrentAccount(long accountNumber, int customerId,  double balance) {
        super(accountNumber, customerId, "CURRENT", balance);
    }

    @Override
    public double getMinimumBalance() {
        return 5000;
    }
}
