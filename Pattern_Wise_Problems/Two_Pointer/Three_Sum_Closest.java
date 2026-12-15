package Pattern_Wise_Problems.Two_Pointer;

import java.util.Arrays;

/*
 * Problem: 3Sum Closest
 *
 * Introduction:
 * Given an integer array nums and an integer target, find three integers
 * in the array whose sum is closest to the target. Return the sum of those
 * three integers.
 *
 * Constraints:
 * - The array contains at least 3 elements.
 * - Each element can be positive, negative, or zero.
 * - Exactly three elements must be selected.
 * - The three elements must be at different indices.
 * - There is always exactly one best answer.
 *
 * Approach:
 * 1. Sort the array to make the Two Pointer technique applicable.
 * 2. Fix one element using a for loop.
 * 3. Initialize two pointers:
 *      - left = i + 1
 *      - right = n - 1
 * 4. Calculate the sum of the three selected elements.
 * 5. Calculate the absolute difference between the current sum and target.
 * 6. If the difference is smaller than the minimum difference found so far,
 *    update minDifference and closestSum.
 * 7. Adjust pointers based on the current sum:
 *      - If sum < target, move left forward to increase the sum.
 *      - Otherwise, move right backward to decrease the sum.
 * 8. Skip duplicate elements while moving pointers to avoid redundant
 *    calculations.
 * 9. Repeat until all possible fixed elements have been considered.
 *
 * Special Algorithm:
 * Two Pointer Technique.
 *
 * Data Structures Used:
 * - Integer Array: Stores the input elements.
 * - Primitive Variables: Maintain pointers, sums, and minimum difference.
 * - No additional data structure is required.
 *
 * Underlying Concepts:
 * - Sorting: Arranges elements in ascending order, allowing efficient
 *   pointer movement.
 * - Two Pointers: Searches for the closest pair after fixing one element.
 * - Greedy Optimization: At each iteration, moves the pointer that can
 *   potentially bring the sum closer to the target.
 * - Absolute Difference: Measures how close the current sum is to target.
 * - Duplicate Handling: Skips repeated values to avoid redundant searches.
 *
 * Complexity Analysis:
 *
 * Time Complexity:
 * - Sorting: O(n log n)
 * - Outer loop: O(n)
 * - Two Pointer traversal: O(n) for each fixed element.
 * - Overall: O(n^2), since O(n^2) dominates O(n log n).
 *
 * Space Complexity:
 * - O(1) auxiliary space, excluding the sorting implementation's
 *   internal stack space.
 */

public class Three_Sum_Closest {

    public static void main(String[] args) {

        int[] nums = new int[] { -1, 2, 1, -4 };
        int target = 1;

        // Sort the array to enable efficient Two Pointer traversal.
        Arrays.sort(nums);

        int n = nums.length;

        int minDifference = Integer.MAX_VALUE;
        int closestSum = 0;

        // Fix one element and search for the closest pair using two pointers.
        for (int i = 0; i <= n - 3; i++) {

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                // Calculate the sum of the three selected elements.
                int sum = nums[i] + nums[left] + nums[right];

                // Update the closest sum whenever a smaller difference is found.
                int difference = Math.abs(target - sum);

                if (difference < minDifference) {
                    minDifference = difference;
                    closestSum = sum;
                }

                // Move pointers based on whether the current sum is smaller
                // or greater than the target.
                if (sum < target) {
                    left++;

                    // Skip duplicate values to avoid redundant calculations.
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                } else {
                    right--;

                    // Skip duplicate values to avoid redundant calculations.
                    while (right > left && nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
            }
        }

        System.out.println(closestSum);

    }

}