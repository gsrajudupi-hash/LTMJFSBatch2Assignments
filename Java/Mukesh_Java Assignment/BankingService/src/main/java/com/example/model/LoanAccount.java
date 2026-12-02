package com.example.model;

public final class LoanAccount extends BankAccount {

    public LoanAccount(long accountNumber, int customerId, double balance) {
        super(accountNumber, customerId, "LOAN", balance);
    }

}
