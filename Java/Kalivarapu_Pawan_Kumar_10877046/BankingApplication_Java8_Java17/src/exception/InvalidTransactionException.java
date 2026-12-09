package exception;

/**
 * Author  : Pawan Kumar
 * Date    : 26-11-2026
 * Time    : 00:58
 * Project : BankingApplication
 *
 */
//Task 34
public class InvalidTransactionException extends RuntimeException{
    public InvalidTransactionException(String message){
        super(message);
    }
}
