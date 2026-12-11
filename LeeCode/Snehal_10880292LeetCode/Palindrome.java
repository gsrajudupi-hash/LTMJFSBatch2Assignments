package leetcode;
public class Palindrome {

    public static boolean isPalindrome(String s) {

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
            }
            else if (!Character.isLetterOrDigit(rightChar)) {
                right--;
            }
            else {
                if (leftChar != rightChar) {
                    return false;
                }

                left++;
                right--;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String s = "madam";

        System.out.println(isPalindrome(s));
    }
}