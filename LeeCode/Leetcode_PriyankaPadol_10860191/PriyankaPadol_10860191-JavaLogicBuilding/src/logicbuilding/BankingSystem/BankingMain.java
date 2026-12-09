package logicbuilding.BankingSystem;

public class BankingMain {

    public static void main(String[] args) {

        BankAccount account =
                new BankAccount("ACC1001", 5000);

        account.displayAccountDetails();

        try {

            account.deposit(2000);

            account.withdraw(1000);

            account.displayAccountDetails();

        } catch (InvalidAmountException e) {

            System.out.println(
                    "Invalid Amount Error: "
                    + e.getMessage()
            );

        } catch (InsufficientFundsException e) {

            System.out.println(
                    "Insufficient Funds Error: "
                    + e.getMessage()
            );
        }
    }
}