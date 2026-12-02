package model;

/**
 * Author  : Pawan Kumar
 * Date    : 23-11-2026
 * Time    : 22:32
 * Project : BankingApplication
 *
 */
public final class SavingsAccount extends BankAccount{

    private double interestRate;

    public SavingsAccount(long accountNumber, int customerId, String accountType, double balance, String status,double interestRate) {
        super(accountNumber, customerId, accountType, balance, status);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

}
