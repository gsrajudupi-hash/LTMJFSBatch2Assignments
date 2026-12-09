package logicbuilding;

import java.util.Scanner;

/**
 * Author  : Pawan Kumar
 * Date    : 03-12-2026
 * Time    : 23:07
 * Project : CoreJava
 *
 */
public class RotateArray {
    static void rotate(int[] a, int k) {
        int n = a.length;
        k %= n;
        reverse(a, 0, n - 1);
        reverse(a, 0, k - 1);
        reverse(a, k, n - 1);
    }

    static void reverse(int[] a, int i, int j) {
        while (i < j) {
            int t = a[i];
            a[i++] = a[j];
            a[j--] = t;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value:");
        int n = sc.nextInt();
        System.out.println("Enter k value:");
        int k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();
        rotate(a, k);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++)
            sb.append(i > 0 ? " " : "").append(a[i]);
        System.out.println(sb);
    }
}
