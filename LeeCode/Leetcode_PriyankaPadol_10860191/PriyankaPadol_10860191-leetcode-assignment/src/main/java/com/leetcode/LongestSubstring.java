package com.leetcode;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {

    public static int lengthOfLongestSubstring(String s) {

        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            // If duplicate character is found,
            // remove characters from the left side
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            // Add current character
            set.add(s.charAt(right));

            // Calculate current substring length
            int currentLength = right - left + 1;

            // Update maximum length
            maxLength = Math.max(maxLength, currentLength);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String s1 = "abcabcbb";
        String s2 = "bbbbb";
        String s3 = "pwwkew";

        System.out.println("abcabcbb -> "
                + lengthOfLongestSubstring(s1));

        System.out.println("bbbbb -> "
                + lengthOfLongestSubstring(s2));

        System.out.println("pwwkew -> "
                + lengthOfLongestSubstring(s3));
    }
}