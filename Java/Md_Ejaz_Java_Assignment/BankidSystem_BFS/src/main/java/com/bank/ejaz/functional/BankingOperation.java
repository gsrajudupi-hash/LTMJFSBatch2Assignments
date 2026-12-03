package com.bank.ejaz.functional;

@FunctionalInterface
public interface BankingOperation {
    double operate(double amount);
}
