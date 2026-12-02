package logic;

import java.util.Arrays;
import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:50:51 PM
* ProjectName	:JavaLogicBuilding
*/
public class ChemicalFactory {

	public static String sortString(String str) {

        char[] chars = str.toCharArray();
        Arrays.sort(chars);

        return new String(chars);
    }

    public static boolean isExplosive(String x, String y) {

        if (y.length() != 2 * x.length()) {
            return false;
        }

        String doubled = x + x;

        return sortString(doubled).equals(sortString(y));
    }

    public static int countExplosivePairs(String[] chemicals) {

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
        int n = Integer.parseInt(sc.nextLine());

        String[] chemicals = new String[n];

        System.out.println("Enter chemical names:");

        for (int i = 0; i < n; i++) {
            chemicals[i] = sc.nextLine();
        }

        int result = countExplosivePairs(chemicals);

        System.out.println("Number of explosive pairs: " + result);

        sc.close();
    }
}
