package com.leetcode;

public class FibonacciNumber {

    public static int fib(int n) {

        // Base cases
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        int first = 0;
        int second = 1;

        // Calculate Fibonacci numbers from 2 to n
        for (int i = 2; i <= n; i++) {

            int next = first + second;

            first = second;
            second = next;
        }

        return second;
    }

    public static void main(String[] args) {

        System.out.println("fib(2) = " + fib(2));
        System.out.println("fib(3) = " + fib(3));
        System.out.println("fib(4) = " + fib(4));
        System.out.println("fib(5) = " + fib(5));
    }
}