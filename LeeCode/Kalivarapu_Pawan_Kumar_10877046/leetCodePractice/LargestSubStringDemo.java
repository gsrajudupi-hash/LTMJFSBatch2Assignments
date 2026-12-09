package leetCodePractice;

/**
 * Author  : Pawan Kumar
 * Date    : 02-12-2026
 * Time    : 21:54
 * Project : CoreJava
 *
 *  Longest Substring Without Repeating Characters
 *
 */
public class LargestSubStringDemo {
    public static int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int ans = 0;
        int[] index = new int[128];
        for (int j = 0, i = 0; j < n; j++) {
            i = Math.max(index[s.charAt(j)], i);
            ans = Math.max(ans, j - i + 1);
            index[s.charAt(j)] = j + 1;
        }
        return ans;
    }

    public static void main(String[] args) {

        String s = "abcabcbb";
        int length = lengthOfLongestSubstring(s);
        System.out.println("The length of the longest substring without repeating characters is: " + length);

    }
}
