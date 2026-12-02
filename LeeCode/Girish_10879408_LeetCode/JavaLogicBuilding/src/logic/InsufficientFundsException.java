package logic;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:18:03 PM
* ProjectName	:JavaLogicBuilding
*/
public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }

}

class InvalidAmountException extends Exception {

    public InvalidAmountException(String message) {
        super(message);
    }
}
