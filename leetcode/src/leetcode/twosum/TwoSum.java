package leetcode.twosum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode #1: Two Sum.
 *
 * Given an integer array nums and an integer target, return the
 * indices of two DIFFERENT elements whose sum equals target.
 *
 * Example: nums = [2, 7, 11, 15], target = 9 -> [0, 1].
 *
 * Each method returns an empty array when no solution exists.
 */
public class TwoSum {

    /**
     * Approach 1: Brute Force (two loops).
     * Human thought: "Compare each number with every number after it."
     *
     * Time: O(n^2). Extra space: O(1).
     */
    public static int[] bruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {};
    }

    /**
     * Approach 2: HashMap (one loop).
     * Human thought: "For this number, calculate what is missing.
     * Have I seen that missing number before? If not, remember
     * this number and its original index."
     *
     * Time: O(n) on average. Extra space: O(n).
     */
    public static int[] hashMap(int[] nums, int target) {
        // Memory: number -> original position in nums.
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            // Example: target 9, current number 2 -> missing number 7.
            int complement = target - nums[i];

            // Search what we have ALREADY stored, not the entire array.
            if (map.containsKey(complement)) {
                return new int[] {map.get(complement), i};
            }

            // Store AFTER checking: never use one element twice.
            map.put(nums[i], i);
        }
        return new int[] {};
    }

    /**
     * Approach 3: Sorting + Two Pointers.
     * Human thought: "Sort the numbers but remember their original
     * positions. Start at the smallest and largest values. If the
     * sum is too small, move left forward; if too large, move right
     * backward."
     *
     * Sorting a COPY with original indices avoids changing nums.
     * Time: O(n log n). Extra space: O(n).
     */
    public static int[] twoPointers(int[] nums, int target) {
        // pairs[k] = {number, ORIGINAL index}
        int[][] pairs = new int[nums.length][2];

        for (int i = 0; i < nums.length; i++) {
            pairs[i][0] = nums[i];
            pairs[i][1] = i;
        }

        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int left = 0;
        int right = pairs.length - 1;

        while (left < right) {
            // Use long to avoid overflow while adding two int values.
            long sum = (long) pairs[left][0] + pairs[right][0];

            if (sum == target) {
                return new int[] {pairs[left][1], pairs[right][1]};
            }
            if (sum < target) {
                left++;  // Need a bigger sum.
            } else {
                right--; // Need a smaller sum.
            }
        }
        return new int[] {};
    }
}
