package javalogicbuilding;

import java.util.Scanner;

public class CollatzSequence {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter n value:");
		long n = sc.nextLong();

		while (n >= 1) {

			System.out.println(n);

			if (n == 1) {
				break;
			}

			if (n % 2 == 0) {
				n = n / 2;
			} else {
				n = 3 * n + 1;
			}
		}

		sc.close();
	}

}
