package com.bank.model;
 
public non-sealed class LoanAccount extends BankAccount {
 
    public LoanAccount(long accountNumber, int customerId,
                       double balance) {
 
        super(accountNumber, customerId,
              "LOAN", balance, "ACTIVE");
    }
}
 