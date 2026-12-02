package com.ltm.asessment;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class LeetCodeSolutions {

	// 1. Valid Palindrome
	static boolean isPalindrome(String s) {
		int l = 0, r = s.length() - 1;
		while (l < r) {
			while (l < r && !Character.isLetterOrDigit(s.charAt(l)))
				l++;
			while (l < r && !Character.isLetterOrDigit(s.charAt(r)))
				r--;
			if (Character.toLowerCase(s.charAt(l++)) != Character.toLowerCase(s.charAt(r--)))
				return false;
		}
		return true;
	}

	// 2. Reverse Integer
	static int reverse(int x) {
		int rev = 0;
		while (x != 0) {
			int d = x % 10;
			x /= 10;
			if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && d > 7))
				return 0;
			if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && d < -8))
				return 0;
			rev = rev * 10 + d;
		}
		return rev;
	}

	// 3. Count Integers With Even Digit Sum
	static int countEven(int num) {
		int count = 0;
		for (int i = 1; i <= num; i++) {
			int sum = 0;
			for (int t = i; t > 0; t /= 10)
				sum += t % 10;
			if (sum % 2 == 0)
				count++;
		}
		return count;
	}

	// 4. Fibonacci Number 
	static int fib(int n) {
		if (n < 2)
			return n;
		int a = 0, b = 1;
		for (int i = 2; i <= n; i++) {
			int c = a + b;
			a = b;
			b = c;
		}
		return b;
	}

	// 5. Two Sum 
	static int[] twoSum(int[] nums, int target) {
		Map<Integer, Integer> seen = new HashMap<>();
		for (int i = 0; i < nums.length; i++) {
			Integer j = seen.get(target - nums[i]);
			if (j != null)
				return new int[] { j, i };
			seen.put(nums[i], i);
		}
		return new int[0];
	}

	// 6. Longest Substring Without Repeating Characters
	static int lengthOfLongestSubstring(String s) {
		int[] last = new int[128]; // last index + 1 of each char
		int best = 0, start = 0;
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			start = Math.max(start, last[c]);
			best = Math.max(best, i - start + 1);
			last[c] = i + 1;
		}
		return best;
	}

	// 7. Minimum Window Substring
	static String minWindow(String s, String t) {
		int[] need = new int[128];
		for (char c : t.toCharArray())
			need[c]++;
		int missing = t.length(), left = 0, bestStart = 0, bestLen = Integer.MAX_VALUE;
		for (int right = 0; right < s.length(); right++) {
			if (need[s.charAt(right)]-- > 0)
				missing--;
			while (missing == 0) {
				if (right - left + 1 < bestLen) {
					bestLen = right - left + 1;
					bestStart = left;
				}
				if (++need[s.charAt(left++)] > 0)
					missing++;
			}
		}
		return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
	}

	// 8. Edit Distance 
	static int minDistance(String a, String b) {
		int m = a.length(), n = b.length();
		int[] prev = new int[n + 1], cur = new int[n + 1];
		for (int j = 0; j <= n; j++)
			prev[j] = j;
		for (int i = 1; i <= m; i++) {
			cur[0] = i;
			for (int j = 1; j <= n; j++) {
				if (a.charAt(i - 1) == b.charAt(j - 1))
					cur[j] = prev[j - 1];
				else
					cur[j] = 1 + Math.min(prev[j - 1], Math.min(prev[j], cur[j - 1]));
			}
			int[] tmp = prev;
			prev = cur;
			cur = tmp;
		}
		return prev[n];
	}

	// 9. Valid Parentheses
	static boolean isValid(String s) {
		Deque<Character> st = new ArrayDeque<>();
		for (char c : s.toCharArray()) {
			if (c == '(')
				st.push(')');
			else if (c == '{')
				st.push('}');
			else if (c == '[')
				st.push(']');
			else if (st.isEmpty() || st.pop() != c)
				return false;
		}
		return st.isEmpty();
	}

	// 10. ZigZag Conversion
	static String convert(String s, int numRows) {
		if (numRows == 1 || numRows >= s.length())
			return s;
		StringBuilder[] rows = new StringBuilder[numRows];
		for (int i = 0; i < numRows; i++)
			rows[i] = new StringBuilder();
		int row = 0, dir = 1;
		for (char c : s.toCharArray()) {
			rows[row].append(c);
			if (row == 0)
				dir = 1;
			else if (row == numRows - 1)
				dir = -1;
			row += dir;
		}
		StringBuilder out = new StringBuilder();
		for (StringBuilder r : rows)
			out.append(r);
		return out.toString();
	}

	public static void main(String[] args) {
		System.out.println("1: " + isPalindrome("A man, a plan, a canal: Panama") + " " + isPalindrome("race a car")
				+ " " + isPalindrome(" "));
		System.out.println("2: " + reverse(123) + " " + reverse(-123) + " " + reverse(120) + " " + reverse(1534236469));
		System.out.println("3: " + countEven(4) + " " + countEven(30));
		System.out.println("4: " + fib(2) + " " + fib(3) + " " + fib(4));
		System.out.println("5: " + Arrays.toString(twoSum(new int[] { 2, 7, 11, 15 }, 9))
				+ Arrays.toString(twoSum(new int[] { 3, 2, 4 }, 6)) + Arrays.toString(twoSum(new int[] { 3, 3 }, 6)));
		System.out.println("6: " + lengthOfLongestSubstring("abcabcbb") + " " + lengthOfLongestSubstring("bbbbb") + " "
				+ lengthOfLongestSubstring("pwwkew"));
		System.out.println("7: " + minWindow("ADOBECODEBANC", "ABC") + " " + minWindow("a", "a") + " ["
				+ minWindow("a", "aa") + "]");
		System.out.println("8: " + minDistance("horse", "ros") + " " + minDistance("intention", "execution"));
		System.out.println("9: " + isValid("()") + " " + isValid("()[]{}") + " " + isValid("(]") + " " + isValid("([])")
				+ " " + isValid("([)]"));
		System.out.println(
				"10: " + convert("PAYPALISHIRING", 3) + " " + convert("PAYPALISHIRING", 4) + " " + convert("A", 1));
	}
}
