package model;

/**
 * Author  : Pawan Kumar
 * Date    : 23-11-2026
 * Time    : 22:35
 * Project : BankingApplication
 *
 */
public final class CurrentAccount extends BankAccount {

    private double overdraftLimit;


    public CurrentAccount(long accountNumber, int customerId, String accountType, double balance, String status, double overdraftLimit) {
        super(accountNumber, customerId, accountType, balance, status);

        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
}
