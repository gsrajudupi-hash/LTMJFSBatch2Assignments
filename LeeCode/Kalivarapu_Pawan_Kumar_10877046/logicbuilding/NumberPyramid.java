package logicbuilding;

import java.util.Scanner;

/**
 * Author  : Pawan Kumar
 * Date    : 01-12-2026
 * Time    : 23:01
 * Project : CoreJava
 *
 */
public class NumberPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int s = 0; s < n - i; s++)
                sb.append(' ');
            for (int j = 1; j <= i; j++)
                sb.append(j);
            for (int j = i - 1; j >= 1; j--)
                sb.append(j);
            System.out.println(sb);
        }
    }
}
