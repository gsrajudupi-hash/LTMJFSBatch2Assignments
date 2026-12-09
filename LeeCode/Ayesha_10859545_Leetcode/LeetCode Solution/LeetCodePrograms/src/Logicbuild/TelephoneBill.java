package Logicbuild;

import java.util.Arrays;
import java.util.Scanner;

public class TelephoneBill {

	public static int[] calculateBill(int[] minutes, int budget) {

        double total = minutes[0] * 0.25
                     + minutes[1] * 1
                     + minutes[2] * 10;

        if (total > budget) {
            return new int[]{1, (int)(total - budget)};
        }

        return new int[]{0, (int) total};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] minutes = new int[3];

        System.out.print("Enter Local call minutes: ");
        minutes[0] = sc.nextInt();

        System.out.print("Enter STD call minutes: ");
        minutes[1] = sc.nextInt();

        System.out.print("Enter ISD call minutes: ");
        minutes[2] = sc.nextInt();

        System.out.print("Enter budget: ");
        int budget = sc.nextInt();

        System.out.println(Arrays.toString(
                calculateBill(minutes, budget)));

        sc.close();
    }
}
