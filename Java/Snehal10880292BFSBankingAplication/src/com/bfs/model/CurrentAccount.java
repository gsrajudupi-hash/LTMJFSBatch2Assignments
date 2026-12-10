package com.bfs.model;
import java.math.BigDecimal;
public class CurrentAccount extends BankAccount {
    public CurrentAccount(long number,int customerId,BigDecimal balance){super(number,customerId,"CURRENT",balance);}
    @Override public BigDecimal minimumBalance(){return new BigDecimal("5000");}
}
