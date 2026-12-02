package javaLogicBuilder.solutions;

import java.util.Scanner;

public class CollatzSequence {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value:");
		long n = sc.nextLong(); // long: 3n+1 can exceed int range for n up to 10^6
		System.out.println(n);
		while (n != 1) {
			n = (n % 2 == 0) ? n / 2 : 3 * n + 1;
			System.out.println(n);
		}
	}
}
