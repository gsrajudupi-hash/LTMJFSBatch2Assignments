package logicbuilding;

import java.util.Scanner;

/**
 * Author  : Pawan Kumar
 * Date    : 01-12-2026
 * Time    : 23:03
 * Project : CoreJava
 *
 */
public class CollatzSequence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to generate its Collatz sequence: ");
        int number=sc.nextInt();

        while(number!=1){
            if(number%2==0){
                number=number/2;
                System.out.println(number);
            } else if (number%2!=0) {
                number=3*number+1;
                System.out.println(number);
            }
        }
    }
}
