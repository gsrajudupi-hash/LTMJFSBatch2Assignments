package com.bank.ejaz.model;

public sealed class BankAccount
        permits SavingsAccount, CurrentAccount, LoanAccount {


    private final long accountNumber;
    private final Customer customer;
    private double balance;
    private final String accountType;

    public BankAccount(long accountNumber,
                       Customer customer,
                       double balance,
                       String accountType) {

        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = balance;
        this.accountType = accountType;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber=" + accountNumber +
                ", customer=" + customer +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}
