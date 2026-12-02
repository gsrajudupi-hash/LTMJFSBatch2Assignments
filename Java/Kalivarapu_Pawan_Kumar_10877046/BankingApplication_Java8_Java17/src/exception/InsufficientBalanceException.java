package exception;

/**
 * Author  : Pawan Kumar
 * Date    : 25-11-2026
 * Time    : 22:52
 * Project : BankingApplication
 *
 */
//Task 34
public class InsufficientBalanceException extends RuntimeException{

    public InsufficientBalanceException(String message){
        super(message);
    }
}
