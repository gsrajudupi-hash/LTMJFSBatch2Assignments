package com.bfs.model;
import java.math.BigDecimal;
public class LoanAccount extends BankAccount {
    public LoanAccount(long number,int customerId,BigDecimal balance){super(number,customerId,"LOAN",balance);}
    @Override public BigDecimal minimumBalance(){return new BigDecimal("0");}
}
