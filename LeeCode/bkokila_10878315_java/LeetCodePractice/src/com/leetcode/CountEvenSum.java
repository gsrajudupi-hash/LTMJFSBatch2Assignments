package com.leetcode;

public class CountEvenSum {

	public static void main(String[] args) {
		System.out.println(countEven(4));
		System.out.println(countEven(30));
	}

	public static int countEven(int num) {
		int count = 0;

		for (int number = 1; number <= num; number++) {
			int sum = 0;
			int value = number;

			while (value > 0) {
				sum += value % 10;
				value /= 10;
			}

			if (sum % 2 == 0) {
				count++;
			}
		}

		return count;
	}
}
