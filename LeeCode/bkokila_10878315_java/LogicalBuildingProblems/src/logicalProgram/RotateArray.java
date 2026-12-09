package logicalProgram;

import java.util.Scanner;


public class RotateArray {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter n value:");
		int n = scanner.nextInt();

		System.out.println("Enter k value:");
		int k = scanner.nextInt();

		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = scanner.nextInt();
		}

		rotateRight(arr, k);

		for (int i = 0; i < arr.length; i++) {
			if (i > 0) {
				System.out.print(" ");
			}
			System.out.print(arr[i]);
		}

		scanner.close();
	}

	public static void rotateRight(int[] arr, int k) {
		if (arr == null || arr.length == 0) {
			return;
		}

		k %= arr.length;
		reverse(arr, 0, arr.length - 1);
		reverse(arr, 0, k - 1);
		reverse(arr, k, arr.length - 1);
	}

	private static void reverse(int[] arr, int left, int right) {
		while (left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
	}
}
