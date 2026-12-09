package logicbuilding.bankingsystem;

public class BankingSystemDemo {
    public static void bankingSystem()
    {
        try
        {
            BankAccount account = new BankAccount("123456", 1000);
            account.deposit(500);
            account.withdraw(200);
            account.withdraw(1500);
            System.out.println();
            BankAccount invalidAccount = new BankAccount("123456", 1000);
            invalidAccount.deposit(-100);
        }
        catch (InvalidAmountException | InsufficientFundsException e)
        {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
