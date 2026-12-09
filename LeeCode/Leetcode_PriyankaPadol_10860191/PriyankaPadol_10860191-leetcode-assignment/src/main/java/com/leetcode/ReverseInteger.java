package com.leetcode;

public class ReverseInteger {

    public static int reverse(int x) {

        int result = 0;

        while (x != 0) {

            // Get the last digit
            int digit = x % 10;

            // Remove the last digit from x
            x = x / 10;

            // Check positive overflow
            if (result > Integer.MAX_VALUE / 10 ||
               (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            // Check negative overflow
            if (result < Integer.MIN_VALUE / 10 ||
               (result == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            // Add digit to reversed number
            result = result * 10 + digit;
        }

        return result;
    }

    public static void main(String[] args) {

        int x1 = 123;
        int x2 = -123;
        int x3 = 120;
        int x4 = 1534236469;

        System.out.println("123 -> " + reverse(x1));
        System.out.println("-123 -> " + reverse(x2));
        System.out.println("120 -> " + reverse(x3));
        System.out.println("1534236469 -> " + reverse(x4));
    }
}