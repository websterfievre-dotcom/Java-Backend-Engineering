package leetcode.twosum;

import java.util.Arrays;

/**
 * Run As > Java Application in Eclipse.
 * Demonstrates all three solutions and checks their answers.
 */
public class TwoSumDemo {

    public static void main(String[] args) {
        runExample(new int[] {2, 7, 11, 15}, 9);
        runExample(new int[] {3, 2, 4}, 6);
        runExample(new int[] {3, 3}, 6);
        runExample(new int[] {-3, 4, 3, 90}, 0);
        runExample(new int[] {1, 2, 3}, 100);
        System.out.println("All test cases passed.");
    }

    private static void runExample(int[] nums, int target) {
        System.out.println("\nnums=" + Arrays.toString(nums) + ", target=" + target);

        int[] brute = TwoSum.bruteForce(nums, target);
        int[] hash = TwoSum.hashMap(nums, target);
        int[] pointers = TwoSum.twoPointers(nums, target);

        check(nums, target, brute);
        check(nums, target, hash);
        check(nums, target, pointers);

        System.out.println("Two loops:       " + Arrays.toString(brute));
        System.out.println("HashMap:         " + Arrays.toString(hash));
        System.out.println("Two pointers:    " + Arrays.toString(pointers));
        // Different approaches may return different valid pairs, when multiple exist.
    }

    private static void check(int[] nums, int target, int[] answer) {
        if (answer.length == 0) {
            // Confirm no distinct pair exists.
            if (TwoSum.bruteForce(nums, target).length != 0) {
                throw new AssertionError("Missed a valid pair");
            }
            return;
        }
        if (answer.length != 2) {
            throw new AssertionError("Expected two indices");
        }
        int a = answer[0];
        int b = answer[1];
        if (a < 0 || b < 0 || a >= nums.length || b >= nums.length || a == b
                || (long) nums[a] + nums[b] != target) {
            throw new AssertionError("Invalid answer: " + Arrays.toString(answer));
        }
    }
}
