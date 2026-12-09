package tollbooth;

/**
 * Author  : Pawan Kumar
 * Date    : 21-11-2026
 * Time    : 21:14
 * Project : TollBoothManagementSystem
 *
 */
public class TollBoothMain {
    public static void main(String[] args) {

        TollBooth tollBooth=new TollBoothImpl();

        Truck truck=new Truck("TG 07D 2026","Ford",16,12000);

        Truck truck2=new Truck("TG 07D 2027","Ashok Layland",8,9000);



        try{
            tollBooth.calculateToll(truck);
            tollBooth.calculateToll(truck2);

            tollBooth.displayData();

        }catch (InvalidTruckException e){
            System.out.println(e.getMessage());
        }
    }
}
