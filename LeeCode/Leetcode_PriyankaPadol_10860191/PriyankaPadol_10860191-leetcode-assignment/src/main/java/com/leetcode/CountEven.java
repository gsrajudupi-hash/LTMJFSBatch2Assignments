package com.leetcode;

public class CountEven {

    public static int countEven(int num) {

        int count = 0;

        // Check every number from 1 to num
        for (int i = 1; i <= num; i++) {

            int temp = i;
            int sum = 0;

            // Find sum of digits
            while (temp > 0) {

                int digit = temp % 10;
                sum = sum + digit;

                temp = temp / 10;
            }

            // Check whether digit sum is even
            if (sum % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int num1 = 4;
        int num2 = 30;

        System.out.println("num = 4, result = " + countEven(num1));
        System.out.println("num = 30, result = " + countEven(num2));
    }
}