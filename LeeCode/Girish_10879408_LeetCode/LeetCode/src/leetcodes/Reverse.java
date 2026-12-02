package leetcodes;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Nov 25, 2026
* Time		:10:19:47 AM
* ProjectName	:LeetCode
*/
public class Reverse {
	
	public int reverse(int x) {
        int reversed = 0;

        while (x != 0) {
            int digit = x % 10;
            x = x / 10;

            // Check positive overflow
            if (reversed > Integer.MAX_VALUE / 10 ||
                (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            // Check negative overflow
            if (reversed < Integer.MIN_VALUE / 10 ||
                (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            reversed = reversed * 10 + digit;
        }

        return reversed;
    }

	public static void main(String[] args) {
		Reverse rev=new Reverse();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your input");
		int num=sc.nextInt();
		System.out.println(rev.reverse(num));

	}

}
