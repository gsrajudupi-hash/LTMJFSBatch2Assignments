package functional;

/**
 * Author  : Pawan Kumar
 * Date    : 23-11-2026
 * Time    : 21:37
 * Project : BankingApplication
 *
 */

// task 2
@FunctionalInterface
public interface BankingOperation {

    double execute(double amount,double balance);
}
