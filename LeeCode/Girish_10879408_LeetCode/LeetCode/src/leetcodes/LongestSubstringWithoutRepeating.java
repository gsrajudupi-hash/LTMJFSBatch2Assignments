package leetcodes;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:36:00 PM
* ProjectName	:LeetCode
*/
public class LongestSubstringWithoutRepeating {

	public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastPosition = new HashMap<>();

        int left = 0;
        int maximumLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char currentCharacter = s.charAt(right);

            if (lastPosition.containsKey(currentCharacter)
                    && lastPosition.get(currentCharacter) >= left) {
                left = lastPosition.get(currentCharacter) + 1;
            }

            lastPosition.put(currentCharacter, right);

            int currentLength = right - left + 1;
            maximumLength = Math.max(maximumLength, currentLength);
        }

        return maximumLength;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the string:");
        String input = scanner.nextLine();

        int result = lengthOfLongestSubstring(input);

        System.out.println(
                "Length of the longest substring without repeating characters: "
                        + result
        );

        scanner.close();
    }
}
