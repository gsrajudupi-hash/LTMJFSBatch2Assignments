package leetcodes;

import java.util.Scanner;

/**
 * Author	:10879408
 * Date		:Nov 27, 2026
 * Time		:9:17:56 AM
 * ProjectName	:LeetCode
 */
public class Fibonacci {
	public int fib(int n) {

		if (n == 0) {
			return 0;
		}

		if (n == 1) {
			return 1;
		}

		int first = 0;
		int second = 1;

		for (int i = 2; i <= n; i++) {
			int next = first + second;

			first = second;
			second = next;
		}

		return second;
	}
	public static void main(String[] args) {
		
		Fibonacci fibonacci=new Fibonacci();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your input");
		int num=sc.nextInt();
		int fib=fibonacci.fib(num);
		System.out.println(fib);
	}

}
