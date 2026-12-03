package assignmentJava17;
/**
*Author  : 10878315
*Date    : 28 Nov 2026
*Time 	 : 9:23:09 pm
*Project : Java17_Assignment
*/

public final class SavingsAccount extends BankAccount {

	SavingsAccount(long accountNum,int id,double balance){
		super(accountNum,id,balance,"ACTIVE");
	}

	@Override
	String getAccountType() {
		return "SAVINGS";
	}

	@Override
	double minimumBalance() {

		return 1000;
	}

}