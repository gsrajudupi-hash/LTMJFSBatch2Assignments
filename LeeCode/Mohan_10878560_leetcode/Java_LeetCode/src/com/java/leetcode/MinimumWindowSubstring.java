package com.java.leetcode;
public class MinimumWindowSubstring {
    public static String minWindow(String s, String t) {
        if (t.length() > s.length()) return "";
        int[] needed = new int[128];
        for (char c : t.toCharArray()) needed[c]++;
        int missing = t.length(), left = 0, start = 0, min = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            if (needed[s.charAt(right)]-- > 0) missing--;
            while (missing == 0) {
                if (right - left + 1 < min) { min = right - left + 1; start = left; }
                if (++needed[s.charAt(left++)] > 0) missing++;
            }
        }
        return min == Integer.MAX_VALUE ? "" : s.substring(start, start + min);
    }
    public static void main(String[] args) {
        System.out.println(minWindow("ADOBECODEBANC", "ABC"));
    }
}
