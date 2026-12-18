/*
 * Problem: Minimum Size Subarray Sum
 *
 * Introduction:
 * Given an array of positive integers nums[] and a target value,
 * find the minimum length of a contiguous subarray whose sum is
 * greater than or equal to the target.
 *
 * If no such subarray exists, return -1 (or print "not found").
 *
 * Example:
 * Input:
 * nums = {2, 3, 1, 2, 4, 3}
 * target = 7
 *
 * Output: 2
 *
 * Explanation:
 * Possible valid subarrays include:
 * {2, 3, 1, 2} -> Sum = 8, Length = 4
 * {3, 1, 2, 4} -> Sum = 10, Length = 4
 * {4, 3}       -> Sum = 7, Length = 2
 *
 * The minimum valid subarray length is 2.
 *
 * Constraints:
 * 1. 1 <= nums.length <= 10^5
 * 2. nums[i] >= 1 (all elements must be positive).
 * 3. target >= 1.
 * 4. The subarray must be contiguous.
 *
 * Approach: Variable-Size Sliding Window
 *
 * 1. Initialize two pointers:
 *    - low = 0
 *    - high = 0
 *
 * 2. Expand the window by adding nums[high] to currSum.
 *
 * 3. Whenever currSum >= target:
 *    - Calculate the current window length.
 *    - Update minLen if the current length is smaller.
 *    - Remove nums[low] from currSum.
 *    - Move low forward to shrink the window.
 *
 * 4. Continue shrinking while the window sum remains >= target.
 *
 * 5. Move high forward to expand the window again.
 *
 * 6. If no valid window is found, report "not found".
 *    Otherwise, print the minimum window length.
 *
 * Special Algorithm:
 * Variable-Size Sliding Window Technique.
 *
 * Underlying Concept:
 * Since all array elements are positive:
 *
 * - Expanding the window increases or maintains its sum.
 * - Shrinking the window decreases its sum.
 *
 * Therefore:
 * - Expand when currSum < target.
 * - Shrink when currSum >= target.
 *
 * The algorithm continuously searches for the smallest valid
 * window without recalculating the sum from scratch.
 *
 * Data Structures Used:
 * 1. Integer Array: Stores the input elements.
 * 2. Variables:
 *    - low: Left boundary of the window.
 *    - high: Right boundary of the window.
 *    - currSum: Sum of the current window.
 *    - minLen: Minimum valid window length found so far.
 *
 * Time Complexity: O(N)
 * - The high pointer traverses the array at most N times.
 * - The low pointer also traverses the array at most N times.
 * - Each element is added and removed at most once.
 * - Overall: O(N).
 *
 * Space Complexity: O(1)
 * - Only a constant number of variables are used.
 * - No additional data structure is required.
 */

public class Maximum_size_subarray_sum {

    public static void main(String[] args) {

        int target = 7;
        int[] nums = new int[] { 2, 3, 1, 2, 4, 3 };

        int n = nums.length;

        int low = 0, high = 0;

        int minLen = n + 1;

        // Step 1: Initialize the current window sum.
        int currSum = 0;

        // Step 2: Expand the window by moving the high pointer.
        while (high < n) {

            // Include the new element in the current window.
            currSum += nums[high];

            // Step 3: Shrink the window while its sum satisfies the target.
            while (currSum >= target) {

                // Calculate the current window length and update minimum.
                int len = high - low + 1;

                minLen = Math.min(minLen, len);

                // Remove the leftmost element and shrink the window.
                currSum -= nums[low];
                low++;
            }

            // Move the right pointer to expand the window.
            high++;

        }

        // Step 4: Check whether any valid subarray was found.
        if (minLen == n + 1) {
            System.out.println("not found");
            return;
        }

        System.out.println(minLen);

    }

}