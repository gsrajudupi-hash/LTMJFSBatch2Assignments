package leetcodes;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
* Author	:10879408
* Date		:Nov 27, 2026
* Time		:9:24:23 AM
* ProjectName	:LeetCode
*/
public class TwoSum {

	public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numberToIndex =
                new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (numberToIndex.containsKey(complement)) {
                return new int[] {
                    numberToIndex.get(complement),
                    i
                };
            }

            numberToIndex.put(nums[i], i);
        }

        // The problem guarantees exactly one solution
        return new int[0];
    }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

	    System.out.print("Enter the number of elements: ");
	    int n = sc.nextInt();

	    int[] nums = new int[n];

	    System.out.println("Enter the array elements:");
	    for (int i = 0; i < n; i++) {
	        nums[i] = sc.nextInt();
	    }

	    System.out.print("Enter the target: ");
	    int target = sc.nextInt();

	    int[] result = twoSum(nums, target);

	    System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");

	}

}
