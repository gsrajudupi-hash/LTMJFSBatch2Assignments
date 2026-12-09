package LogicBuilding;

public class TelephoneBill {

    public static long[] calculateBill(int[] minutes, int budget){
        double total = (minutes[0] * 0.25) + (minutes[1] * 1.0) + (minutes[2] * 10.0);

        int status;
        long amount;

        if(total > budget){
            status = 1;
            amount = Math.round(total - budget);
        }
        else {
            status = 0;
            amount = Math.round(total);
        }
        return new long[]{status, amount};
    }

    public static void main(String[] args) {
        int[] minutes = {100, 50, 10};
        int budget = 1000;
        long[] result = calculateBill(minutes, budget);
        System.out.println("Status: " + result[0]);
        System.out.println("Amount: " + result[1]);
    }
}
