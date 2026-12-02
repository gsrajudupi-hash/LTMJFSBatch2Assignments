package tollbooth;

/**
 * Author  : Pawan Kumar
 * Date    : 21-11-2026
 * Time    : 19:54
 * Project : TollBoothManagementSystem
 *
 */
public class TollBoothImpl implements TollBooth {

    private int totalTrucks;
    private double totalReceipts;

    public TollBoothImpl() {
        totalTrucks = 0;
        totalReceipts = 0.0;
    }


    @Override
    public double calculateToll(Truck truck) throws InvalidTruckException{

        int axles = truck.getNumberOfAxles();
        int totalWeight = truck.getTotalWeight();

        if(axles <=0 || totalWeight <=0){
            throw new InvalidTruckException("Axles or total weight should be greater than zero");
        }

        int axleCharge = 5*axles;
        int weightCharge=(totalWeight/500)*10;

        int totalToll = axleCharge+weightCharge;

        totalTrucks++;
        totalReceipts+=totalToll;

        return totalToll;

    }

    @Override
    public void displayData(){

        System.out.println("Total number of trucks processed: "+totalTrucks);
        System.out.println("Total receipts collected: $"+totalReceipts);

    }

    @Override
    public void collectReceipts(){

        System.out.println("Collecting receipts: $"+totalReceipts);
        totalTrucks=0;
        totalReceipts=0.0;

    }


}
