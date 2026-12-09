package leetcode;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * Given a string s, find the length of the longest substring without duplicate characters.
 */
public class LongestSubstring {
    public static int longestSubstringWithoutRepeatingChar(String s) {
        int maxLen = 0;
        int left = 0;
        Set<Character> set = new HashSet<>();
        for (int right = 1; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
