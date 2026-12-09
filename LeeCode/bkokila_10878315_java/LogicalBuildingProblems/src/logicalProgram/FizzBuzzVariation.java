package logicalProgram;

import java.util.Scanner;

public class FizzBuzzVariation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter n value:");
		int n = sc.nextInt();

		printFizzBuzz(n);
		sc.close();
	}

	public static void printFizzBuzz(int n) {
		for (int num = 1; num <= n; num++) {
			if (num % 3 == 0 && num % 5 == 0) {
				System.out.println("FizzBuzz");
			} else if (num % 3 == 0) {
				System.out.println("Fizz");
			} else if (num % 5 == 0) {
				System.out.println("Buzz");
			} else {
				System.out.println(num);
			}
		}
	}
}
