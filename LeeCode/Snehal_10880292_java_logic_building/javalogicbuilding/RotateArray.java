package javalogicbuilding;

import java.util.Scanner;

public class RotateArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter n value:");
		int n = sc.nextInt();

		System.out.println("Enter k value:");
		int k = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter " + n + " array elements:");

		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		k = k % n;

		for (int i = 0; i < k; i++) {

			int last = arr[n - 1];

			for (int j = n - 1; j > 0; j--) {
				arr[j] = arr[j - 1];
			}

			arr[0] = last;
		}

		System.out.println("Rotated Array:");

		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}

		sc.close();
	}
}
