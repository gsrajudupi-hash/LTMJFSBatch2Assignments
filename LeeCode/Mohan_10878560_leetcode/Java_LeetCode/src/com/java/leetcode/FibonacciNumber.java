package com.java.leetcode;
public class FibonacciNumber {
    public static int fib(int n) {
        if (n < 2) return n;
        int a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            int next = a + b;
            a = b; b = next;
        }
        return b;
    }
    public static void main(String[] args) {
        System.out.println(fib(4));
    }
}
