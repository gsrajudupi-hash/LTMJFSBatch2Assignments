package logic;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:48:03 PM
* ProjectName	:JavaLogicBuilding
*/
public class CollatzSequence {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n value: ");
        long n = sc.nextLong();

        while (n != 1) {

            System.out.println(n);

            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
        }

        System.out.println(1);

        sc.close();
    }
}
