package assignmentJava17;
/**
*Author  : 10878315
*Date    : 28 Nov 2026
*Time 	 : 9:20:30 pm
*Project : Java17_Assignment
*/

public class InvalidAccountException extends RuntimeException { 
	InvalidAccountException(String m){super(m);
	} 
}
class InsufficientBalanceException extends RuntimeException { 
	InsufficientBalanceException(String m){super(m);
	} 
}
class InvalidTransactionException extends RuntimeException { 
	InvalidTransactionException(String m){super(m);
	} 
}
class CustomerNotFoundException extends RuntimeException { 
	CustomerNotFoundException(String m){super(m);
	} 
}
