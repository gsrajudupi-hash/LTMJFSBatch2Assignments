package logicbuilding;

/**
 * You are working in a chemical factory. Each chemical in the factory is represented by a string. You have to group the chemicals in such a way that no two explosive chemicals are together.
 * You are given an array of size N, denoting the names of N chemicals. Let x and y be two strings representing two chemicals.
 * Let z = x + x (For example, if x=”abc” then z=”abcabc”).
 * The chemicals x and y are said to be explosive if we can jumble the characters of string z to get chemical y.
 * Your task is to return the number of pairs of chemicals that are explosive.
 * Input Specification:
 * input1: An integer N denoting the size of the array.
 * input2: An array of strings denoting the names of N chemicals.
 * Output Specification:
 * An integer denoting the number of pairs of chemicals that are explosive.
 * Example 1:
 * input1: 5
 * input2: {"hacker", "int", "niitnt", "hackhackerer", "long"}.
 * Output: 2
 * Explanation:
 * There are two explosive pairs:
 * Pair {"int", "niitnt"} where x="int" and y="niitnt" is explosive as z = "intint" can be rearranged to form y="niitnt".
 * Pair {"hacker", "hackhackerer"} where x="hacker" and y="hackhackerer" is explosive as z = "hackerhacker" can be
 * rearranged to form y="hackhackerer". Therefore, the answer is 2.
 */
public class ChemicalFactory {

    public static int countExplosivePairs(int n, String[] chemicals) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                String x = chemicals[i];
                String y = chemicals[j];
                String z = x + x;
                if (isJumble(z, y)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static boolean isJumble(String z, String y) {
        if (z.length() != y.length()) {
            return false;
        }
        int[] count = new int[256];
        for (char c : z.toCharArray()) {
            count[c]++;
        }
        for (char c : y.toCharArray()) {
            count[c]--;
            if (count[c] < 0) {
                return false;
            }
        }
        return true;
    }

}

