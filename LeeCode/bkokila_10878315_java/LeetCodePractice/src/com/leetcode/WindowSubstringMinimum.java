package com.leetcode;

public class WindowSubstringMinimum {

	public static void main(String[] args) {
		System.out.println(minWindow("ADOBECODEBANC", "ABC"));
		System.out.println(minWindow("a", "a"));
		System.out.println(minWindow("a", "aa"));
	}

	public static String minWindow(String s, String t) {
		if (s.length() == 0 || t.length() == 0 || s.length() < t.length()) {
			return "";
		}

		int[] needed = new int[128];
		for (int i = 0; i < t.length(); i++) {
			needed[t.charAt(i)]++;
		}

		int left = 0;
		int formed = 0;
		int required = t.length();
		int start = 0;
		int minimumLength = Integer.MAX_VALUE;

		for (int right = 0; right < s.length(); right++) {
			char rightCharacter = s.charAt(right);

			if (needed[rightCharacter] > 0) {
				formed++;
			}
			needed[rightCharacter]--;

			while (formed == required) {
				int windowLength = right - left + 1;

				if (windowLength < minimumLength) {
					minimumLength = windowLength;
					start = left;
				}

				char leftCharacter = s.charAt(left);
				needed[leftCharacter]++;

				if (needed[leftCharacter] > 0) {
					formed--;
				}
				left++;
			}
		}

		if (minimumLength == Integer.MAX_VALUE) {
			return "";
		}

		return s.substring(start, start + minimumLength);
	}
}
