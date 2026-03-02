package org.example.leetcode;

import java.util.HashMap;
import java.util.Map;

public class Q1_TwoSum {
//    Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
//
//    You may assume that each input would have exactly one solution, and you may not use the same element twice.
//
//    You can return the answer in any order.
//
//
//
//            Example 1:
//
//    Input: nums = [2,7,11,15], target = 9
//    Output: [0,1]
//    Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
//    Example 2:
//
//    Input: nums = [3,2,4], target = 6
//    Output: [1,2]
//    Example 3:
//
//    Input: nums = [3,3], target = 6
//    Output: [0,1]
//
//
//    Constraints:
//
//            2 <= nums.length <= 104
//            -109 <= nums[i] <= 109
//            -109 <= target <= 109
//    Only one valid answer exists.
    public static void main(String[] args) {
        int[] nums = {2,7,11,15};
        int target = 9;
        for (int i : twoSum(nums, target)) {
            System.out.println(i);
        }
    }

    public static int[] twoSum(int[] nums, int target) {

        // K: 值, V: 索引位址
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i]; // 找補數

            // 直接嘗試獲取，減少重複 lookup
            Integer complementIndex = map.get(complement);

            if (complementIndex != null) {
                return new int[] { complementIndex, i };
            }

            map.put(nums[i], i);
        }
        // 實務上習慣回傳空陣列而非 null
        return new int[0];
    }
}
