package com.java.leetcode;
public class EvenDigitSum {
    public static int countEven(int num) {
        int count = 0;
        for (int i = 1; i <= num; i++) {
            int value = i, sum = 0;
            while (value > 0) { sum += value % 10; value /= 10; }
            if (sum % 2 == 0) count++;
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(countEven(30));
    }
}
