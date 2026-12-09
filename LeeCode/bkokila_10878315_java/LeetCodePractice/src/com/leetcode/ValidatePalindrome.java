package com.leetcode;


public class ValidatePalindrome {

	public static void main(String[] args) {
		System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
		System.out.println(isPalindrome("race a car"));
		System.out.println(isPalindrome(" "));
		System.out.println(isPalindrome("Kokila"));
	}

	public static boolean isPalindrome(String str) {
		int left = 0;
		int right = str.length() - 1;

		while (left < right) {
			while (left < right && !Character.isLetterOrDigit(str.charAt(left))) {
				left++;
			}

			while (left < right && !Character.isLetterOrDigit(str.charAt(right))) {
				right--;
			}

			if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))) {
				return false;
			}

			left++;
			right--;
		}

		return true;
	}
}
