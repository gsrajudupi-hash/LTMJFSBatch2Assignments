package com.bank.model;
 
public final class CurrentAccount extends BankAccount {
 
    public CurrentAccount(long accountNumber, int customerId,
                          double balance) {
 
        super(accountNumber, customerId,
              "CURRENT", balance, "ACTIVE");
    }
}