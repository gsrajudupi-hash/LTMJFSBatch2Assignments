package Logicbuild;

class InsufficientFundsException extends Exception {

    InsufficientFundsException(String message) {
        super(message);
    }
}

class InvalidAmountException extends Exception {

    InvalidAmountException(String message) {
        super(message);
    }
}

class BankAccount {

    String accountNumber;
    double balance;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Deposit amount must be positive.");
        }

        balance += amount;

        System.out.println("Deposited: $" + amount
                + ", New Balance: $" + balance);
    }

    void withdraw(double amount)
            throws InvalidAmountException, InsufficientFundsException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Withdrawal amount must be positive.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient funds for this withdrawal.");
        }

        balance -= amount;

        System.out.println("Withdrew: $" + amount
                + ", New Balance: $" + balance);
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("123456", 1000);

        try {
            account.deposit(500);
            account.withdraw(200);
            account.withdraw(1500);

        } catch (InvalidAmountException
                 | InsufficientFundsException e) {

            System.out.println("Transaction Error: "
                    + e.getMessage());
        }
    }
}