package leetcode;

/**
 *
 * Determine the minimum number of operations required to convert one string into another, where operations include
 * insert, delete, and replace.
 *
 * Given two strings word1 and word2, return the minimum number of operations required to convert word1 to word2.
 *
 * You have the following three operations permitted on a word:
 *
 * Insert a character
 * Delete a character
 * Replace a character
 *
 *
 * Example 1:
 *
 * Input: word1 = "horse", word2 = "ros"
 * Output: 3
 * Explanation:
 * horse -> rorse (replace 'h' with 'r')
 * rorse -> rose (remove 'r')
 * rose -> ros (remove 'e')
 * Example 2:
 *
 * Input: word1 = "intention", word2 = "execution"
 * Output: 5
 * Explanation:
 * intention -> inention (remove 't')
 * inention -> enention (replace 'i' with 'e')
 * enention -> exention (replace 'n' with 'x')
 * exention -> exection (replace 'n' with 'c')
 * exection -> execution (insert 'u')
 *
 *
 * Constraints:
 *
 * 0 <= word1.length, word2.length <= 500
 * word1 and word2 consist of lowercase English letters.
 */
public class EditDistance {
    public static int minDistance(String word1, String word2)
    {
        if (word1 == null)
        {
            word1 = "";
        }
        if (word2 == null)
        {
            word2 = "";
        }
        int[] previous = new int[word2.length() + 1];
        int[] current = new int[word2.length() + 1];
        for (int j = 0; j <= word2.length(); j++)
        {
            previous[j] = j;
        }
        for (int i = 1; i <= word1.length(); i++)
        {
            current[0] = i;
            for (int j = 1; j <= word2.length(); j++)
            {
                if (word1.charAt(i - 1) == word2.charAt(j - 1))
                {
                    current[j] = previous[j - 1];
                } else
                {
                    current[j] = 1 + Math.min(previous[j], Math.min(current[j - 1], previous[j - 1]));
                }
            }
            int[] temp = previous;
            previous = current;
            current = temp;
        }
        return previous[word2.length()];
    }
}
