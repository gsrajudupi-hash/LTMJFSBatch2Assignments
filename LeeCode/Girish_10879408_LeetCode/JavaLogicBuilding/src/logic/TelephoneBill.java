package logic;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:50:01 PM
* ProjectName	:JavaLogicBuilding
*/
public class TelephoneBill {

	public static int[] calculateBill(int[] calls, int budget) {

        double localCost = calls[0] * 0.25;
        double stdCost = calls[1] * 1.0;
        double isdCost = calls[2] * 10.0;

        int totalCost = (int) (localCost + stdCost + isdCost);

        int[] result = new int[2];

        if (totalCost > budget) {
            result[0] = 1;
            result[1] = totalCost - budget;
        } else {
            result[0] = 0;
            result[1] = totalCost;
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] calls = new int[3];

        System.out.print("Enter Local call minutes: ");
        calls[0] = sc.nextInt();

        System.out.print("Enter STD call minutes: ");
        calls[1] = sc.nextInt();

        System.out.print("Enter ISD call minutes: ");
        calls[2] = sc.nextInt();

        System.out.print("Enter monthly budget: ");
        int budget = sc.nextInt();

        int[] result = calculateBill(calls, budget);

        System.out.println(
            "Output: {" + result[0] + "," + result[1] + "}"
        );

        sc.close();
    }
}
