package logicbuilding;

import java.util.Scanner;

public class RotateArray {

    // Method to reverse part of an array
    public static void reverse(int[] arr, int start, int end) {

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    // Method to rotate array to the right
    public static void rotate(int[] arr, int k) {

        int n = arr.length;

        // Handles case where k is greater than array size
        k = k % n;

        // Step 1: Reverse complete array
        reverse(arr, 0, n - 1);

        // Step 2: Reverse first k elements
        reverse(arr, 0, k - 1);

        // Step 3: Reverse remaining elements
        reverse(arr, k, n - 1);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n value: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter k value: ");
        int k = scanner.nextInt();

        System.out.println("Enter " + n + " array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        rotate(arr, k);

        System.out.println("Rotated Array:");

        for (int value : arr) {
            System.out.print(value + " ");
        }

        scanner.close();
    }
}