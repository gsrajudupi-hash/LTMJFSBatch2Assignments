package com.bank.model;
 
public final class SavingsAccount extends BankAccount {
 
    public SavingsAccount(long accountNumber, int customerId,
                          double balance) {
 
        super(accountNumber, customerId,
              "SAVINGS", balance, "ACTIVE");
    }
}