package leetcodes;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:39:38 PM
* ProjectName	:LeetCode
*/
public class ValidParentheses {

	public static boolean isValid(String s) {
        if (s == null || s.length() % 2 != 0) {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char currentCharacter = s.charAt(i);

            if (currentCharacter == '('
                    || currentCharacter == '{'
                    || currentCharacter == '[') {
                stack.push(currentCharacter);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }

                char openingBracket = stack.pop();

                boolean isMatchingPair =
                        (currentCharacter == ')'
                                && openingBracket == '(')
                        || (currentCharacter == '}'
                                && openingBracket == '{')
                        || (currentCharacter == ']'
                                && openingBracket == '[');

                if (!isMatchingPair) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter parentheses:");
        String input = scanner.nextLine();

        boolean result = isValid(input);

        System.out.println("Is the input valid? " + result);

        scanner.close();
    }
}
