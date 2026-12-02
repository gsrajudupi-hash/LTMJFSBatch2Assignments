package logic;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:19:15 PM
* ProjectName	:JavaLogicBuilding
*/
public class BankAccount {

	private String accountNumber;
    private double balance;

    public BankAccount(
            String accountNumber,
            double balance) {

        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
    

    public String getAccountNumber() {
		return accountNumber;
	}



	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}



	public double getBalance() {
		return balance;
	}



	public void setBalance(double balance) {
		this.balance = balance;
	}



	public void deposit(double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Deposit amount must be positive."
            );
        }

        balance += amount;

        System.out.println(
                "Deposited: $" + amount
                + ", New Balance: $" + balance
        );
    }

    public void withdraw(double amount)
            throws InvalidAmountException,
            InsufficientFundsException {

        if (amount <= 0) {

            throw new InvalidAmountException(
                    "Withdrawal amount must be positive."
            );
        }

        if (amount > balance) {

            throw new InsufficientFundsException(
                    "Insufficient funds for this withdrawal."
            );
        }

        balance -= amount;

        System.out.println(
                "Withdrew: $" + amount
                + ", New Balance: $" + balance
        );
    }
}
