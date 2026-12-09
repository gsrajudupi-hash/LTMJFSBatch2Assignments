package logicbuilding;

import java.util.Scanner;

/**
 * Author  : Pawan Kumar
 * Date    : 01-12-2026
 * Time    : 22:58
 * Project : CoreJava
 *
 */
public class FizzBuzz {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check FizzBuzz: ");
        int number = sc.nextInt();

        for (int i = 1; i <= number; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }
}
