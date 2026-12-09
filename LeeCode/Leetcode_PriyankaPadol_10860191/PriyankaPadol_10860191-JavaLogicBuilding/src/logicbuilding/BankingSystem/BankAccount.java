package logicbuilding.BankingSystem;

public class BankAccount {

    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero."
            );
        }

        balance = balance + amount;

        System.out.println(
                "Deposited: " + amount
        );
    }

    // Withdraw money
    public void withdraw(double amount)
            throws InvalidAmountException,
                   InsufficientFundsException {

        if (amount <= 0) {

            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance) {

            throw new InsufficientFundsException(
                    "Insufficient balance."
            );
        }

        balance = balance - amount;

        System.out.println(
                "Withdrawn: " + amount
        );
    }

    // Display account details
    public void displayAccountDetails() {

        System.out.println(
                "Account Number: " + accountNumber
        );

        System.out.println(
                "Current Balance: " + balance
        );
    }
}