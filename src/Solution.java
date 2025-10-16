import java.util.*;

public class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> pair = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int reversed = target - nums[i];
            if (pair.containsKey(reversed)) {//check if pair is already existed
                return new int[] { pair.get(reversed), i };
            }
            pair.put(nums[i], i);//doesn't exist, store it
        }
        throw new IllegalArgumentException("No solution");
    }

    // Example test
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {7,9, 1, 14};
        System.out.println(java.util.Arrays.toString(sol.twoSum(nums, 8)));

    }
}
