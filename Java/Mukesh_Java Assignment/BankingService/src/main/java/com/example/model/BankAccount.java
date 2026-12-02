package com.example.model;

public sealed abstract class BankAccount permits SavingsAccount, CurrentAccount, LoanAccount
{

    private final long accountNumber;
    private final int customerId;
    private final String accountType;
    private double balance;
    private String status = "ACTIVE";

    public BankAccount(long accountNumber, int customerId, String accountType, double balance) {
        if(accountNumber <= 0 || customerId <= 0 || balance < 0){
            throw new IllegalArgumentException("Invalid account details");
        }
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getMinimumBalance(){
        return 0;
    }

    public void credit(double amount){
        balance += amount;
    }

    public void debit(double amount){
        balance -= amount;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber=" + accountNumber +
                ", customerId=" + customerId +
                ", accountType='" + accountType + '\'' +
                ", balance=" + balance +
                ", status='" + status + '\'' +
                '}';
    }
}
