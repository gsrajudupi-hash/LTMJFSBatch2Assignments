package logicbuilding;

import java.util.Arrays;

public class ChemicalFactory {

    // Checks whether x and y form an explosive pair
    public static boolean isExplosive(String x, String y) {

        // y must be twice the length of x
        if (y.length() != 2 * x.length()) {
            return false;
        }

        // Create x + x
        String doubled = x + x;

        // Convert both strings into character arrays
        char[] first = doubled.toCharArray();
        char[] second = y.toCharArray();

        // Sort both character arrays
        Arrays.sort(first);
        Arrays.sort(second);

        // Compare sorted arrays
        return Arrays.equals(first, second);
    }

    // Counts all explosive pairs
    public static int countExplosivePairs(String[] chemicals) {

        int count = 0;

        for (int i = 0; i < chemicals.length; i++) {

            for (int j = i + 1; j < chemicals.length; j++) {

                // Check both possible directions
                if (isExplosive(chemicals[i], chemicals[j])
                        || isExplosive(chemicals[j], chemicals[i])) {

                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {

        String[] chemicals = {
                "hacker",
                "int",
                "niitnt",
                "hackhackerer",
                "long"
        };

        int result = countExplosivePairs(chemicals);

        System.out.println("Number of explosive pairs: " + result);
    }
}