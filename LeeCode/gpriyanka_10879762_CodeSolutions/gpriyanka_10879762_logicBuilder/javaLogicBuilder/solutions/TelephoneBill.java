package javaLogicBuilder.solutions;

import java.util.Arrays;

public class TelephoneBill {

	static int[] solve(int[] a, int budget) {
		double spent = a[0] * 0.25 + a[1] * 1.0 + a[2] * 10.0;
		if (spent > budget)
			return new int[] { 1, (int) (spent - budget) };
		return new int[] { 0, (int) spent };
	}

	public static void main(String[] args) {
		System.out.println(Arrays.toString(solve(new int[] { 100, 100, 100 }, 1200))); 
		System.out.println(Arrays.toString(solve(new int[] { 100, 100, 200 }, 1200))); 
	}
}
