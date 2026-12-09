package leetcode;

/**
 * @author 10858636
 * @date 25-11-2026 10:11
 */
public class LeetcodeMain {
    public static void main(String[] args)
    {
        //1. Is valid palindrome
        boolean isValidPalindrome = ValidPalindrome.isPalindrome("A man, a plan, a canal: Panama");
        System.out.println("isValidPalindrome: " + isValidPalindrome);
        //2. Reverse integer
        int reversedInteger = ReverseInteger.reverse(123);
        System.out.println("reversedInteger: " + reversedInteger);
        //3. Integer with even digit sum
        int count = IntegerWithEvenDigSum.integerWithEvenDigitSum(30);
        System.out.println("count: " + count);
        //4. Fibonacci number
        int fibonacciNumber = FibonacciNumber.fibonacci(10);
        System.out.println("fibonacciNumber: " + fibonacciNumber);
        //5. Two sum
        int[] nums = TwoSum.twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println("nums: " + nums[0] + ", " + nums[1]);
        //6.Longest substring without repeating characters
        int longestSubstringLength = LongestSubstring.longestSubstringWithoutRepeatingChar("abcabcbb");
        System.out.println("longestSubstringLength: " + longestSubstringLength);
        //7. Min window substring
        String minWindow = MinWindowSubstring.minWindowSubstring("ADOBECODEBANC", "ABC");
        System.out.println("minWindow: " + minWindow);
        //8. Edit Distance:
        EditDistance.minDistance("horse", "ros");
        //9. Valid parentheses
        System.out.println("isStringValid: " + ValidParentheses.isStringValid("(]){}"));
        //10. ZigZag Conversion:
        String zigZagConverted = ZigZagConversion.convert("PAYPALISHIRING", 3);
        System.out.println("zigZagConverted: " + zigZagConverted);
    }
}
