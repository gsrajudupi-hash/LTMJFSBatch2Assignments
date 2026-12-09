package LogicBuilding;

public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }

    static class InvalidAmountException extends Exception {
        public InvalidAmountException(String message) {
            super(message);
        }
    }

    static class BankAccount {
        String accountNumber;
        double balance;

        public BankAccount(String accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public void deposit(double amount) throws InvalidAmountException, InsufficientFundsException {
            if (amount <= 0) {
                throw new InvalidAmountException("Deposit amount must be greater than zero.");
            }
            if (amount > balance) {
                throw new InsufficientFundsException("Insufficient funds for deposit.");
            }
            balance = balance - amount;
            System.out.println("Withdraw: $" + amount + " | New Balance: $" + balance);
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456", 1000.0);
        try {
            account.deposit(500.0); // Valid deposit
        } catch (InvalidAmountException | InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            account.deposit(-100);
        } catch (InvalidAmountException | InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}