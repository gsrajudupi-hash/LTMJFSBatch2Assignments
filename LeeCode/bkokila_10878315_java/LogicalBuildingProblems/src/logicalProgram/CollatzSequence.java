package logicalProgram;

import java.util.Scanner;

public class CollatzSequence {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter n value:");
		int n = scanner.nextInt();

		printCollatzSequence(n);
		scanner.close();
	}

	public static void printCollatzSequence(int n) {
		if (n < 1) {
			return;
		}

		while (n != 1) {
			System.out.println(n);

			if (n % 2 == 0) {
				n = n / 2;
			} else {
				n = 3 * n + 1;
			}
		}

		System.out.println(1);
	}
}
