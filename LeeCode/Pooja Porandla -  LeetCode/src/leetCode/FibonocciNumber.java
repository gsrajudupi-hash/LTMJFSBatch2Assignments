package leetCode;

import java.util.Scanner;

public class FibonocciNumber {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        int first = 0;
        int second = 1;

        if (n == 0) {
            System.out.println("Fibonacci number = " + first);
        } else if (n == 1) {
            System.out.println("Fibonacci number = " + second);
        } else {

            for (int i = 2; i <= n; i++) {
                int next = first + second;
                first = second;
                second = next;
            }

            System.out.println("Fibonacci number = " + second);
        }

        scanner.close();
    }
}
