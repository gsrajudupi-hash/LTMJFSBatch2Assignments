package leetCode;

public class EditDistance {

    public static void main(String[] args) {

        String word1 = "horse";
        String word2 = "ros";

        int rows = word1.length();
        int columns = word2.length();

        int[][] dp = new int[rows + 1][columns + 1];

        // Convert word1 to an empty string using deletions
        for (int i = 0; i <= rows; i++) {
            dp[i][0] = i;
        }

        // Convert an empty string to word2 using insertions
        for (int j = 0; j <= columns; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= columns; j++) {

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {

                    dp[i][j] = dp[i - 1][j - 1];

                } else {

                    int insert = dp[i][j - 1];
                    int delete = dp[i - 1][j];
                    int replace = dp[i - 1][j - 1];

                    dp[i][j] = 1 + Math.min(
                            insert,
                            Math.min(delete, replace)
                    );
                }
            }
        }

        System.out.println("Minimum operations = " + dp[rows][columns]);
    }
}
