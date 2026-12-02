package leetcodes;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Nov 27, 2026
* Time		:9:10:30 AM
* ProjectName	:LeetCode
*/
public class SumOfEvenDigit {

	public int countEven(int num) {
        int count = 0;

        for (int i = 1; i <= num; i++) {
            int number = i;
            int sum = 0;

            // Calculate digit sum
            while (number > 0) {
                int digit = number % 10;
                sum += digit;
                number /= 10;
            }

            // Check whether digit sum is even
            if (sum % 2 == 0) {
                count++;
            }
        }

        return count;
    }
	public static void main(String[] args) {
		SumOfEvenDigit digit=new SumOfEvenDigit();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your input");
		int num=sc.nextInt();
		int sum=digit.countEven(num);
		System.out.println(sum);

	}

}
