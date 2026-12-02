package tollbooth;


/**
 * Author 	:10879762
 * Date  	:20 Nov 2026
 * Time 	:12:35:05 pm
 * Project	:TollBoothManagement
 * 
 * Represents a custom checked exception for invalid
 * truck information.
 *
 * This exception is thrown when truck details such as
 * identification, manufacturer, number of axles,
 * or total weight fail validation.
 * 
 **/

public class InvalidTruckException extends Exception {

	private static final long serialVersionUID = 1L;

	public InvalidTruckException(String message) {
		super(message);
	}
}