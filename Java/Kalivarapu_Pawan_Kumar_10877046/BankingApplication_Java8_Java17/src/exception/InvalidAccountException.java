package exception;

/**
 * Author  : Pawan Kumar
 * Date    : 26-11-2026
 * Time    : 00:57
 * Project : BankingApplication
 *
 */
//Task 34
public class InvalidAccountException extends RuntimeException{

    public InvalidAccountException(String message){
        super(message);
    }
}
