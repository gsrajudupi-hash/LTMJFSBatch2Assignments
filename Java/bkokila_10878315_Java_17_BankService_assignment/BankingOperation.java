package assignmentJava17;
/**
*Author  : 10878315
*Date    : 28 Nov 2026
*Time 	 : 9:12:55 pm
*Project : Java17_Assignment
*/

@FunctionalInterface
public interface BankingOperation {
	double execute(double amount, double balance);
}
