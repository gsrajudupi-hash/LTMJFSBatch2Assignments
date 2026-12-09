package com.leetcode;


public class Fibonacci {

	public static void main(String[] args) {
		System.out.println(fib(2));
		System.out.println(fib(3));
		System.out.println(fib(4));
	}

	public static int fib(int n) {
		if (n == 0) {
			return 0;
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
}