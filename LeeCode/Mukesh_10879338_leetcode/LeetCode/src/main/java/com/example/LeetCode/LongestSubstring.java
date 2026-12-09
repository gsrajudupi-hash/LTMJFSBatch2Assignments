package com.example.LeetCode;

import java.util.Arrays;

public class LongestSubstring {

    public static int lengthOfLongestSubstring(String s) {

       int[] lastSeen = new int[128];
       Arrays.fill(lastSeen, -1);
       int left = 0;
       int maxLength = 0;

         for (int right = 0; right < s.length(); right++) {
             char current = s.charAt(right);
             if (lastSeen[current] >= left) {
                 left = lastSeen[current] + 1;
             }
             lastSeen[current] = right;
             maxLength = Math.max(maxLength, right - left + 1);
         }
         return maxLength;
    }

    public static void main(String[] args) {
        String input = "abcabcbb";
        int result = lengthOfLongestSubstring(input);
        System.out.println(result);
    }

}
