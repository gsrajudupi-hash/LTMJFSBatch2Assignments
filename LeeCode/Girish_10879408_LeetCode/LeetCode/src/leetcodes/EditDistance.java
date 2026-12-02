package leetcodes;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:38:17 PM
* ProjectName	:LeetCode
*/
public class EditDistance {

	public static int minDistance(String word1, String word2) {
        int firstLength = word1.length();
        int secondLength = word2.length();

        int[][] dp = new int[firstLength + 1][secondLength + 1];

        // Convert word1 to an empty string using deletions.
        for (int i = 0; i <= firstLength; i++) {
            dp[i][0] = i;
        }

        // Convert an empty string to word2 using insertions.
        for (int j = 0; j <= secondLength; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= firstLength; i++) {
            for (int j = 1; j <= secondLength; j++) {

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    int insertOperation = dp[i][j - 1];
                    int deleteOperation = dp[i - 1][j];
                    int replaceOperation = dp[i - 1][j - 1];

                    dp[i][j] = 1 + Math.min(
                            insertOperation,
                            Math.min(deleteOperation, replaceOperation)
                    );
                }
            }
        }

        return dp[firstLength][secondLength];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first word:");
        String word1 = scanner.nextLine();

        System.out.println("Enter the second word:");
        String word2 = scanner.nextLine();

        int result = minDistance(word1, word2);

        System.out.println("Minimum number of operations: " + result);

        scanner.close();
    }
}
