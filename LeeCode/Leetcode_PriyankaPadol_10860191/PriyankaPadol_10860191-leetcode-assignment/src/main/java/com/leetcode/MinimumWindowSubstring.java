package com.leetcode;

import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {

    public static String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }

        // Store required characters and their counts
        Map<Character, Integer> targetMap = new HashMap<>();

        for (char ch : t.toCharArray()) {
            targetMap.put(ch, targetMap.getOrDefault(ch, 0) + 1);
        }

        Map<Character, Integer> windowMap = new HashMap<>();

        int required = targetMap.size();
        int formed = 0;

        int left = 0;

        int minLength = Integer.MAX_VALUE;
        int minStart = 0;

        // Expand window using right pointer
        for (int right = 0; right < s.length(); right++) {

            char rightChar = s.charAt(right);

            windowMap.put(
                rightChar,
                windowMap.getOrDefault(rightChar, 0) + 1
            );

            // Check whether this character now satisfies requirement
            if (targetMap.containsKey(rightChar)
                    && windowMap.get(rightChar).intValue()
                    == targetMap.get(rightChar).intValue()) {

                formed++;
            }

            // Try to shrink the valid window
            while (formed == required) {

                // Update minimum window
                if (right - left + 1 < minLength) {

                    minLength = right - left + 1;
                    minStart = left;
                }

                char leftChar = s.charAt(left);

                windowMap.put(
                    leftChar,
                    windowMap.get(leftChar) - 1
                );

                // Check if removing this character
                // makes the window invalid
                if (targetMap.containsKey(leftChar)
                        && windowMap.get(leftChar)
                        < targetMap.get(leftChar)) {

                    formed--;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(minStart, minStart + minLength);
    }

    public static void main(String[] args) {

        String s = "ADOBECODEBANC";
        String t = "ABC";

        String result = minWindow(s, t);

        System.out.println("Minimum Window = " + result);
    }
}