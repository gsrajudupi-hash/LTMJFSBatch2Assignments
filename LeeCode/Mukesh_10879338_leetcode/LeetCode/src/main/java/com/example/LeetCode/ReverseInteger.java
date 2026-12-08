package com.example.LeetCode;

public class ReverseInteger {

    public static int reverse(int x) {
        int result = 0;
        while (x != 0) {
            int digit = x % 10;
            if (result > Integer.MAX_VALUE / 10 || (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }
            if (result < Integer.MIN_VALUE / 10 || (result == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }
            result = result * 10 + digit;
            x = x / 10;
        }
        return result;
    }

    public static void main(String[] args){
        int number = 123;
        int reversedNumber = reverse(number);
        System.out.println(reversedNumber);
    }
}

