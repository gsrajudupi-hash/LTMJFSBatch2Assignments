package com.bfs.model;
import java.math.BigDecimal;
import java.util.Objects;
public abstract class BankAccount {
    private long accountNumber;
    private int customerId;
    private String accountType, status;
    private BigDecimal balance;
    protected BankAccount(long accountNumber,int customerId,String accountType,BigDecimal balance){
        this.accountNumber=accountNumber;this.customerId=customerId;this.accountType=accountType;this.balance=balance;this.status="ACTIVE";
    }
    public long getAccountNumber(){return accountNumber;}
    public int getCustomerId(){return customerId;}
    public String getAccountType(){return accountType;}
    public String getStatus(){return status;}
    public BigDecimal getBalance(){return balance;}
    public void setBalance(BigDecimal balance){this.balance=balance;}
    public void setStatus(String status){this.status=status;}
    public abstract BigDecimal minimumBalance();
    @Override public boolean equals(Object obj){return obj instanceof BankAccount && accountNumber==((BankAccount)obj).accountNumber;}
    @Override public int hashCode(){return Objects.hash(accountNumber);}
    @Override public String toString(){return accountNumber+" | Customer: "+customerId+" | "+accountType+" | Balance: "+balance+" | "+status;}
}
