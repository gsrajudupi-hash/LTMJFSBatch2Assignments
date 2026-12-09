package leetCode;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {

    public static void main(String[] args) {

        String s = "abcabcbb";

        Set<Character> characters = new HashSet<>();

        int left = 0;
        int maximumLength = 0;

        for (int right = 0; right < s.length(); right++) {

            while (characters.contains(s.charAt(right))) {
                characters.remove(s.charAt(left));
                left++;
            }

            characters.add(s.charAt(right));

            int currentLength = right - left + 1;
            maximumLength = Math.max(maximumLength, currentLength);
        }

        System.out.println("Longest substring length = " + maximumLength);
    }
}