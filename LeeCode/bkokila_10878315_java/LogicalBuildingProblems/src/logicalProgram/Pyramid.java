package logicalProgram;

import java.util.Scanner;


public class Pyramid {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter n value:");
		int n = sc.nextInt();

		printNumberPyramid(n);
		sc.close();
	}

	public static void printNumberPyramid(int n) {
		
		for (int row = 1; row <= n; row++) {
			for (int space = n - row; space > 0; space--) {
				System.out.print(" ");
			}

			for (int number = 1; number <= row; number++) {
				System.out.print(number);
			}

			for (int number = row - 1; number >= 1; number--) {
				System.out.print(number);
			}

			System.out.println();
		}
	}
}
