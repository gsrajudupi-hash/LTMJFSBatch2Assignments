package com.bank.ejaz.model;

public final class SavingsAccount extends BankAccount {

    private double interestRate;

    public SavingsAccount(long accountNumber,
                          Customer customer,
                          double balance,
                          String accountType,
                          double interestRate) {

        super(accountNumber, customer, balance, accountType);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public String toString() {
        return "SavingsAccount{" +
                "accountNumber=" + getAccountNumber() +
                ", customer=" + getCustomer().getName() +
                ", balance=" + getBalance() +
                ", accountType='" + getAccountType() + '\'' +
                ", interestRate=" + interestRate +
                '}';
    }
}
