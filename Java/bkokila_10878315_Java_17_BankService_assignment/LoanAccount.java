package assignmentJava17;
/**
*Author  : 10878315
*Date    : 28 Nov 2026
*Time 	 : 9:21:38 pm
*Project : Java17_Assignment
*/

public non-sealed class LoanAccount extends BankAccount {

	LoanAccount(long accountNum,int id,double balance){
		super(accountNum,id,balance,"ACTIVE");
	}

	@Override
	String getAccountType() {
		return "LOAN";
	}

	@Override
	double minimumBalance() {
		return 0;
	}

}
