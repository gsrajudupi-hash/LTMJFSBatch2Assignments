package com.bfs.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Transaction {
    private long transactionId, accountNumber;
    private String transactionType, description;
    private BigDecimal amount;
    private LocalDateTime transactionDate;
    public Transaction(long id,long number,String type,BigDecimal amount,String description){
        this.transactionId=id;this.accountNumber=number;this.transactionType=type;this.amount=amount;
        this.description=description;this.transactionDate=LocalDateTime.now();
    }
    public long getTransactionId(){return transactionId;}
    public long getAccountNumber(){return accountNumber;}
    public String getTransactionType(){return transactionType;}
    public BigDecimal getAmount(){return amount;}
    public LocalDateTime getTransactionDate(){return transactionDate;}
    public String getDescription(){return description;}
    @Override public String toString(){return transactionId+" | Account: "+accountNumber+" | "+transactionType+" | "+amount+" | "+transactionDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"))+" | "+description;}
}
