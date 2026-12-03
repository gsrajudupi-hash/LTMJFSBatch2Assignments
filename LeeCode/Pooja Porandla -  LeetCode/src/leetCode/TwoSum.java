package leetCode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        Map<Integer, Integer> numberMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int requiredNumber = target - nums[i];

            if (numberMap.containsKey(requiredNumber)) {
                int[] result = {numberMap.get(requiredNumber), i};

                System.out.println("Indices = " + Arrays.toString(result));
                return;
            }

            numberMap.put(nums[i], i);
        }

        System.out.println("No solution found");
    }
}
