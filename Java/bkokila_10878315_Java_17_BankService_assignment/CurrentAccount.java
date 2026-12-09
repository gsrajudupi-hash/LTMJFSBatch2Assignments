package assignmentJava17;
/**
*Author  : 10878315
*Date    : 28 Nov 2026
*Time 	 : 9:16:20 pm
*Project : Java17_Assignment
*/

public final class CurrentAccount extends BankAccount {

	CurrentAccount(long n,int c,double b){
		super(n,c,b,"ACTIVE");
	}

	@Override
	String getAccountType() {
		return "CURRENT";
	}

	@Override
	double minimumBalance() {
		return 5000;
	}

}