package logicbuilding;

import java.util.Scanner;

public class CollatzSequence {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int n = scanner.nextInt();

        System.out.print("Collatz Sequence: ");

        while (n != 1) {

            System.out.print(n + " ");

            // If number is even
            if (n % 2 == 0) {
                n = n / 2;
            }

            // If number is odd
            else {
                n = 3 * n + 1;
            }
        }

        // Print final 1
        System.out.println(1);

        scanner.close();
    }
}