package javaLogicBuilder.solutions;

import java.util.Scanner;

public class LongestSubstring {
    static int longest(String s) {
        int[] last = new int[256];
        int best = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            start = Math.max(start, last[c]);
            best = Math.max(best, i - start + 1);
            last[c] = i + 1;
        }
        return best;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(longest(sc.nextLine().trim()));
    }
}
