package leetCodePractice;

/**
 * Author  : Pawan Kumar
 * Date    : 02-12-2026
 * Time    : 21:52
 * Project : CoreJava
 *
 * You are given an array of integers nums and an integer target, return indices of the two
 * numbers such that they add up to target.
 * You may assume that each input would have exactly one solution, and you may not use the
 * same element twice.
 * You can return the answer in any order
 *
 */
public class TwoSumDemo {

    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        throw new IllegalArgumentException("No two sum solution");
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = twoSum(nums, target);
        System.out.println("Indices of the two numbers that add up to " + target + " are: " + result[0] + " and " + result[1]);

    }
}
