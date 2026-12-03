package com.bank.ejaz.model;

public final class LoanAccount extends BankAccount {

    private double loanAmount;
    private double interestRate;

    public LoanAccount(long accountNumber,
                       Customer customer,
                       double balance,
                       String accountType,
                       double loanAmount,
                       double interestRate) {

        super(accountNumber, customer, balance, accountType);
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public String toString() {
        return "LoanAccount{" +
                "accountNumber=" + getAccountNumber() +
                ", customer=" + getCustomer().getName() +
                ", balance=" + getBalance() +
                ", accountType='" + getAccountType() + '\'' +
                ", loanAmount=" + loanAmount +
                ", interestRate=" + interestRate +
                '}';
    }
}
