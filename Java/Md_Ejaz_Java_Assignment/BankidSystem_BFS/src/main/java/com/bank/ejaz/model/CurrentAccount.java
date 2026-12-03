package com.bank.ejaz.model;

public final class CurrentAccount extends BankAccount {

    private double overdraftLimit;

    public CurrentAccount(long accountNumber,
                          Customer customer,
                          double balance,
                          String accountType,
                          double overdraftLimit) {

        super(accountNumber, customer, balance, accountType);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String toString() {
        return "CurrentAccount{" +
                "accountNumber=" + getAccountNumber() +
                ", customer=" + getCustomer().getName() +
                ", balance=" + getBalance() +
                ", accountType='" + getAccountType() + '\'' +
                ", overdraftLimit=" + overdraftLimit +
                '}';
    }
}