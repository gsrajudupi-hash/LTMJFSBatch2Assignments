package leetcode;

public class MinimumWindowSubstring {
	public static String minWindow(String s, String t) {
		if (t.length() > s.length())
			return "";
		int[] needed = new int[128];
		for (char c : t.toCharArray())
			needed[c]++;
		int left = 0, remaining = t.length(), bestStart = 0, bestLength = Integer.MAX_VALUE;
		for (int right = 0; right < s.length(); right++) {
			if (needed[s.charAt(right)]-- > 0)
				remaining--;
			while (remaining == 0) {
				if (right - left + 1 < bestLength) {
					bestStart = left;
					bestLength = right - left + 1;
				}
				if (++needed[s.charAt(left++)] > 0)
					remaining++;
			}
		}
		return bestLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLength);
	}

	public static void main(String[] args) {
		System.out.println(minWindow("ADOBECODEBANC", "ABC"));
	}
}
