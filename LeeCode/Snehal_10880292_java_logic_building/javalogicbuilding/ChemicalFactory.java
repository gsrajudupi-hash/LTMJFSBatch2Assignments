package javalogicbuilding;

import java.util.Arrays;

public class ChemicalFactory {

	public static int countExplosivePairs(int input1, String[] input2) {

		int count = 0;

		for (int i = 0; i < input1; i++) {

			for (int j = 0; j < input1; j++) {

				if (i == j) {
					continue;
				}

				String x = input2[i];
				String y = input2[j];

				if (y.length() == 2 * x.length()) {

					String z = x + x;

					char[] arr1 = z.toCharArray();
					char[] arr2 = y.toCharArray();

					Arrays.sort(arr1);
					Arrays.sort(arr2);

					if (Arrays.equals(arr1, arr2)) {
						count++;
					}
				}
			}
		}

		return count;
	}

	public static void main(String[] args) {

		String[] input2 = { "abc", "int", "niitnt", "acfbf", "h" };

		int input1 = input2.length;

		int result = countExplosivePairs(input1, input2);

		System.out.println(result);
	}

}
