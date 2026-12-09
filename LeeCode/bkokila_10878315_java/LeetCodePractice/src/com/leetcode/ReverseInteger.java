package com.leetcode;


public class ReverseInteger {

	public static void main(String[] args) {
		int num1=123;
		int num2=-123;
		int num3=120;
		System.out.println("Reverse Integer for "+num1+ " is : "+reverse(num1));
		System.out.println("Reverse Integer for "+num2+ " is : "+reverse(num2));
		System.out.println("Reverse Integer for "+num3+ " is : "+reverse(num3));
	}

	public static int reverse(int x) {
		int reversed = 0;

		while (x != 0) {
			int digit = x % 10;

			if (reversed > Integer.MAX_VALUE / 10 || (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
				return 0;
			}

			if (reversed < Integer.MIN_VALUE / 10 || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
				return 0;
			}

			reversed = reversed * 10 + digit;
			x /= 10;
		}

		return reversed;
	}
}