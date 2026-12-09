package leetcode;

/**
 * @author 10858636
 * @date 25-11-2026 10:09
 * <p>
 * A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and
 * removing all non-alphanumeric characters, it reads the same forward and backward.
 * Alphanumeric characters include letters and numbers.
 */
public class ValidPalindrome {
    public static boolean isPalindrome(String s) {
        //check if first char = last char. move from left to middle and right to middle
        if (s.isEmpty()) {
            return true;
        }
        s = s.toLowerCase();
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            char leftChar = s.charAt(left);
            char rightChar = s.charAt(right);
            if (!Character.isLetterOrDigit(leftChar)) {
                left++;
            } else if (!Character.isLetterOrDigit(rightChar)) {
                right--;
            } else {
                if (leftChar != rightChar) {
                    return false;
                } else {
                    left++;
                    right--;
                }
            }
        }
        return true;
    }
}