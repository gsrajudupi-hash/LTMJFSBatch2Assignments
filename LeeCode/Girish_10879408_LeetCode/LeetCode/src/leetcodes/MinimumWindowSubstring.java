package leetcodes;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:37:15 PM
* ProjectName	:LeetCode
*/
public class MinimumWindowSubstring {

	public static String minWindow(String s, String t) {
        if (s == null || t == null
                || s.length() == 0
                || t.length() == 0
                || t.length() > s.length()) {
            return "";
        }

        int[] requiredFrequency = new int[128];

        for (int i = 0; i < t.length(); i++) {
            requiredFrequency[t.charAt(i)]++;
        }

        int left = 0;
        int right = 0;
        int requiredCharacters = t.length();

        int minimumLength = Integer.MAX_VALUE;
        int minimumStart = 0;

        while (right < s.length()) {
            char rightCharacter = s.charAt(right);

            if (requiredFrequency[rightCharacter] > 0) {
                requiredCharacters--;
            }

            requiredFrequency[rightCharacter]--;
            right++;

            while (requiredCharacters == 0) {
                int currentWindowLength = right - left;

                if (currentWindowLength < minimumLength) {
                    minimumLength = currentWindowLength;
                    minimumStart = left;
                }

                char leftCharacter = s.charAt(left);

                requiredFrequency[leftCharacter]++;

                if (requiredFrequency[leftCharacter] > 0) {
                    requiredCharacters++;
                }

                left++;
            }
        }

        if (minimumLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(minimumStart, minimumStart + minimumLength);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter string s:");
        String s = scanner.nextLine();

        System.out.println("Enter string t:");
        String t = scanner.nextLine();

        String result = minWindow(s, t);

        if (result.isEmpty()) {
            System.out.println("No valid minimum window substring found.");
        } else {
            System.out.println("Minimum window substring: " + result);
        }

        scanner.close();
    }
}
