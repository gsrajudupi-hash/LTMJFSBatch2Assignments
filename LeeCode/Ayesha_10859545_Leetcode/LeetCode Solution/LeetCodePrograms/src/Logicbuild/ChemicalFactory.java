package Logicbuild;

import java.util.Arrays;
import java.util.Scanner;

public class ChemicalFactory {

	public static boolean isExplosive(String x, String y) {

        if (y.length() != 2 * x.length()) {
            return false;
        }

        char[] first = (x + x).toCharArray();
        char[] second = y.toCharArray();

        Arrays.sort(first);
        Arrays.sort(second);

        return Arrays.equals(first, second);
    }

    public static int countPairs(String[] chemicals) {

        int count = 0;

        for (int i = 0; i < chemicals.length; i++) {

            for (int j = i + 1; j < chemicals.length; j++) {

                if (isExplosive(chemicals[i], chemicals[j])
                        || isExplosive(chemicals[j], chemicals[i])) {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of chemicals: ");
        int n = sc.nextInt();

        String[] chemicals = new String[n];

        System.out.println("Enter chemical names:");

        for (int i = 0; i < n; i++) {
            chemicals[i] = sc.next();
        }

        System.out.println("Explosive pairs: "
                + countPairs(chemicals));

        sc.close();
    }
}
