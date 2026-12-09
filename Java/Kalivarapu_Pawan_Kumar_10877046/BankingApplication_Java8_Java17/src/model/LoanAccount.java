package model;

/**
 * Author  : Pawan Kumar
 * Date    : 23-11-2026
 * Time    : 22:39
 * Project : BankingApplication
 *
 */
public non-sealed class LoanAccount extends BankAccount{

    private double loanAmount;
    private double interestRate;


    public LoanAccount(long accountNumber, int customerId, String accountType, double balance, String status,double loanAmount, double interestRate) {
        super(accountNumber, customerId, accountType, balance, status);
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
}
