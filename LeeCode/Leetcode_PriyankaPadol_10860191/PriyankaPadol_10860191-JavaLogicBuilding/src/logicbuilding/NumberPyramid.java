package logicbuilding;

import java.util.Scanner;

public class NumberPyramid {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n value: ");
        int n = scanner.nextInt();

        // Controls the rows
        for (int i = 1; i <= n; i++) {

            // Print spaces
            for (int space = 1; space <= n - i; space++) {
                System.out.print(" ");
            }

            // Print numbers in increasing order
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            // Print numbers in decreasing order
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }

            // Move to next line
            System.out.println();
        }

        scanner.close();
    }
}