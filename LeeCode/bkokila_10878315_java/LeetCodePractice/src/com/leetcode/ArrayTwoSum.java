package com.leetcode;

import java.util.HashMap;
import java.util.Map;


public class ArrayTwoSum {

	public static void main(String[] args) {
		printIndices(twoSum(new int[] { 2, 7, 11, 15 }, 9));
		printIndices(twoSum(new int[] { 3, 2, 4 }, 6));
		printIndices(twoSum(new int[] { 3, 3 }, 6));
	}

	public static int[] twoSum(int[] nums, int target) {
		Map<Integer, Integer> valueToIndex = new HashMap<Integer, Integer>();

		for (int i = 0; i < nums.length; i++) {
			int required = target - nums[i];

			if (valueToIndex.containsKey(required)) {
				return new int[] { valueToIndex.get(required), i };
			}

			valueToIndex.put(nums[i], i);
		}

		return new int[] {};
	}

	private static void printIndices(int[] indices) {
		System.out.println("[" + indices[0] + "," + indices[1] + "]");
	}
}