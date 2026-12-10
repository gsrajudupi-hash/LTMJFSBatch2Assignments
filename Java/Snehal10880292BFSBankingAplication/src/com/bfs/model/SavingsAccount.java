package com.bfs.model;
import java.math.BigDecimal;
public class SavingsAccount extends BankAccount {
    public SavingsAccount(long number,int customerId,BigDecimal balance){super(number,customerId,"SAVINGS",balance);}
    @Override public BigDecimal minimumBalance(){return new BigDecimal("1000");}
}
