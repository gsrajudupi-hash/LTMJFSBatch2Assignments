package logicbuilding;

import java.util.Arrays;
import java.util.Scanner;

public class TelephoneBill {

    public static int[] calculateBill(int[] calls, int budget) {

        // Call rates
        double localRate = 0.25;
        double stdRate = 1.0;
        double isdRate = 10.0;

        // Calculate total bill
        double totalBill =
                (calls[0] * localRate)
                + (calls[1] * stdRate)
                + (calls[2] * isdRate);

        // PDF says the result amount should be integer
        int amount = (int) totalBill;

        // If bill exceeds budget
        if (amount > budget) {

            int exceededAmount = amount - budget;

            return new int[] {1, exceededAmount};
        }

        // Bill is within budget
        return new int[] {0, amount};
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] calls = new int[3];

        System.out.print("Enter Local call minutes: ");
        calls[0] = scanner.nextInt();

        System.out.print("Enter STD call minutes: ");
        calls[1] = scanner.nextInt();

        System.out.print("Enter ISD call minutes: ");
        calls[2] = scanner.nextInt();

        System.out.print("Enter monthly budget: ");
        int budget = scanner.nextInt();

        int[] result = calculateBill(calls, budget);

        System.out.println("Result: " + Arrays.toString(result));

        scanner.close();
    }
}