package logicbuilding.bankingsystem;

public class BankAccount {
    private final String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance)
    {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) throws InvalidAmountException
    {
        if (amount < 0)
        {
            throw new InvalidAmountException("Deposit amount must be positive.");
        }
        balance += amount;
        System.out.println("Deposited: $" + amount + ", New Balance: $" + balance);
    }

    public void withdraw(double amount) throws InsufficientFundsException, InvalidAmountException
    {
        if (amount < 0)
        {
            throw new InvalidAmountException("Withdrawal amount must be positive.");
        }
        if (amount > balance)
        {
            throw new InsufficientFundsException("Insufficient funds for this withdrawal.");
        }
        balance -= amount;
        System.out.println("Withdrew: $" + amount + ", New Balance: $" + balance);
    }
}
