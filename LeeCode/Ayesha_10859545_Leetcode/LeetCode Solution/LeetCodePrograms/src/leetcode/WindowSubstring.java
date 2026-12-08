package leetcode;

import java.util.HashMap;
import java.util.Map;

public class WindowSubstring {

	public static String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }

        Map<Character, Integer> map = new HashMap<>();

        // Store frequency of characters in t
        for (char ch : t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int left = 0;
        int count = t.length();
        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if (map.getOrDefault(ch, 0) > 0) {
                count--;
            }

            map.put(ch, map.getOrDefault(ch, 0) - 1);

            // Shrink window when all characters are found
            while (count == 0) {

                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);

                map.put(leftChar, map.get(leftChar) + 1);

                if (map.get(leftChar) > 0) {
                    count++;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minLength);
    }

    public static void main(String[] args) {

        String s1 = "ADOBECODEBANC";
        String t1 = "ABC";

        String s2 = "a";
        String t2 = "a";

        String s3 = "a";
        String t3 = "aa";

        System.out.println(minWindow(s1, t1));
        System.out.println(minWindow(s2, t2));
        System.out.println("\"" + minWindow(s3, t3) + "\"");
    }
}
