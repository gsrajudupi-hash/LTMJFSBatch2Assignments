package com.leetcode;

import java.util.HashMap;
import java.util.Map;

public class LongestSubString {

	public static void main(String[] args) {
		
		String s1="abcabcbb";
		String s2="bbbbb";
		String s3="pwwkew";
		System.out.println("Longest Substring of "+s1+"is :" +lengthOfLongestSubstring(s1));
		System.out.println("Longest Substring of "+s2+"is :" +lengthOfLongestSubstring(s2));
		System.out.println("Longest Substring of "+s3+"is :" +lengthOfLongestSubstring(s3));
	}

	public static int lengthOfLongestSubstring(String s) {
		Map<Character, Integer> lastIndex = new HashMap<Character, Integer>();
		int left = 0;
		int longest = 0;

		for (int right = 0; right < s.length(); right++) {
			char current = s.charAt(right);

			if (lastIndex.containsKey(current)) {
				left = Math.max(left, lastIndex.get(current) + 1);
			}

			lastIndex.put(current, right);
			longest = Math.max(longest, right - left + 1);
		}

		return longest;
	}
}