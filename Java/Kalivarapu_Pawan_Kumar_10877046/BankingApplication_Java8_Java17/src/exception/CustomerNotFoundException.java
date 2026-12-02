package exception;

/**
 * Author  : Pawan Kumar
 * Date    : 26-11-2026
 * Time    : 00:59
 * Project : BankingApplication
 *
 */

//Task 34
public class CustomerNotFoundException extends RuntimeException{
    public CustomerNotFoundException(String message){
        super(message);
    }
}
