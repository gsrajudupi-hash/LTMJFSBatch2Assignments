package logicbuilding;

/**
 * Author  : Pawan Kumar
 * Date    : 04-12-2026
 * Time    : 23:10
 * Project : CoreJava
 *
 */


class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    } }
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    } }


class BankAccount{

    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double amount) {
        this.accountNumber = accountNumber;
        balance = amount;
    }

    public void deposit(double amount) throws InvalidAmountException {
        if(amount <= 0)
            throw new InvalidAmountException("Amount should be greater than 0");
            balance += amount;
            System.out.println("Deposited: " + amount + ", New Balance: " + balance);


    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0)
            throw new InvalidAmountException("Withdrawal amount must be positive.");
        if (amount > balance)
            throw new InsufficientFundsException("Insufficient funds for this withdrawal.");
        balance -= amount;
        System.out.println("Withdrew: $" + amount + ", New Balance: $" + balance);
    }


}
public class BankingSystem {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("123456", 1000);

        try{
        account.deposit(500);
        account.withdraw(200);
        account.withdraw(1500);}
        catch (InvalidAmountException | InsufficientFundsException e){
            System.out.println(e.getMessage());
        }
    }
}
