package Logicbuild;

import java.util.Scanner;

public class CollatzSequence {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n value: ");
        long n = sc.nextLong();

        while (n != 1) {

            System.out.print(n + " ");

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

