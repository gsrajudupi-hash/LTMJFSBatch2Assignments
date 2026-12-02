package logic;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:20:26 PM
* ProjectName	:JavaLogicBuilding
*/
public class BankingSystem {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount account =
                new BankAccount(
                        accountNumber,
                        balance
                );

        System.out.println(
                "1. Deposit"
        );
        System.out.println(
                "2. Withdraw"
        );

        System.out.print(
                "Enter operation: "
        );

        int operation = sc.nextInt();

        System.out.print(
                "Enter amount: "
        );

        double amount = sc.nextDouble();

        try {

            if (operation == 1) {

                account.deposit(amount);

            } else if (operation == 2) {

                account.withdraw(amount);

            } else {

                System.out.println(
                        "Invalid operation."
                );
            }

        } catch (InvalidAmountException
                 | InsufficientFundsException e) {

            System.out.println(
                    "Transaction Error: "
                    + e.getMessage()
            );
        }

        sc.close();
    }
}
