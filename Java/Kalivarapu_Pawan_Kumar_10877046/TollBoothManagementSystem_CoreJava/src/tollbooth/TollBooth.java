package tollbooth;

/**
 * Author  : Pawan Kumar
 * Date    : 21-11-2026
 * Time    : 19:46
 * Project : TollBoothManagementSystem
 *
 */
public interface TollBooth {

    double calculateToll(Truck truck) throws InvalidTruckException;

    void displayData();

    void collectReceipts();

}
