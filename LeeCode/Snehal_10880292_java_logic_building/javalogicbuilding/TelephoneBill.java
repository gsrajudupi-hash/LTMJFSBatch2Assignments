package javalogicbuilding;

import java.util.Arrays;

public class TelephoneBill {

	public static int[] calculateBill(int[] input1, int input2) {

		double local = input1[0] * 0.25;
		double std = input1[1] * 1;
		double isd = input1[2] * 10;

		int totalBill = (int) (local + std + isd);

		if (totalBill > input2) {
			return new int[] { 1, totalBill - input2 };
		} else {
			return new int[] { 0, totalBill };
		}
	}

	public static void main(String[] args) {

		int[] input1 = { 100, 100, 100 };
		int input2 = 1200;

		int[] result = calculateBill(input1, input2);

		System.out.println(Arrays.toString(result));
	}

}
