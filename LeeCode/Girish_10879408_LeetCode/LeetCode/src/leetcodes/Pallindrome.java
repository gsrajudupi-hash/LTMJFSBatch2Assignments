package leetcodes;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Nov 25, 2026
* Time		:10:11:18 AM
* ProjectName	:LeetCode
*/
public class Pallindrome {
	
	public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // Skip non-alphanumeric characters from the left
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            // Skip non-alphanumeric characters from the right
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Compare characters ignoring case
            char leftChar = Character.toLowerCase(s.charAt(left));
            char rightChar = Character.toLowerCase(s.charAt(right));

            if (leftChar != rightChar) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
	
	public static void main(String[] args) {
		Pallindrome p=new Pallindrome();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your input");
		String str=sc.nextLine();
		System.out.println(p.isPalindrome(str));

	}

}
