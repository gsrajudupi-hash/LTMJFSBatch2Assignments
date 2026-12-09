package logicbuilding;

import java.util.Arrays;

/**
 * Write a Java program to rotate an array to the right by k steps, where k is non-negative. The array should be
 * rotated in-place.
 */
public class RotateArray {
    public static int[] rotateArray(int[] nums, int k)
    {
        if (nums.length == 0) {
            return nums;
        }
        k = k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
        return nums;
    }

    private static void reverse(int[] nums, int start, int end)
    {
        while (start < end) {
            int tmp = nums[start];
            nums[start++] = nums[end];
            nums[end--] = tmp;
        }
    }
}
