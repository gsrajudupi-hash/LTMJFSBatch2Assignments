package trucktollbooth;
/**
 *Author  : 10878315
 *Date    : 2 Dec 2026
 *Project : CoreJavaAssignment
 */

public interface ITollBoothService {
    void calculateToll (Truck truck);
    void displayTotals();
    void collectReceipts();

}
