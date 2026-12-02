package logic;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:52:01 PM
* ProjectName	:JavaLogicBuilding
*/
public class LongestSubstring {

	public static int longestSubstring(String str) {

        Map<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            if (map.containsKey(ch)
                    && map.get(ch) >= left) {

                left = map.get(ch) + 1;
            }

            map.put(ch, right);

            maxLength =
                    Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.nextLine();

        System.out.println(
            "Length of longest substring: "
            + longestSubstring(str)
        );

        sc.close();
    }
}
