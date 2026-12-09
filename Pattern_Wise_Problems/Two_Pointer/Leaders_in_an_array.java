package Pattern_Wise_Problems.Two_Pointer;

import java.util.ArrayList;
import java.util.List;

public class Leaders_in_an_array {
    /*
     * Problem:
     * Given an integer array nums, print all leaders of the array.
     *
     * A leader is an element that is greater than or equal to every element on
     * its right. In particular, the rightmost element is always a leader.
     *
     * Example:
     * nums = [1, 2, 5, 3, 1, 2]
     * The leaders are [5, 3, 2], and the output is [5, 3, 2].
     *
     * Constraints:
     * - 1 <= nums.length <= 10^5 (for a typical LeetCode/GFG problem)
     * - Integer values may be positive, negative, or zero
     * - Equal values to the right are included because the leader condition is
     * "greater than or equal to", not strictly greater
     *
     * Algorithm: backward linear scan
     * Data structure: ArrayList, used to preserve the leaders from left to right
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for the resulting ArrayList
     *
     * Note: addFirst() is used because ArrayList is being scanned from right
     * to left, while the required output must be stored from left to right.
     */
    public static void main(String[] args) {

        int[] nums = { 2, 6, 2 };

        List<Integer> leaders = new ArrayList<>();

        int n = nums.length;

        // The last element has no element to its right, so it is always a leader.
        leaders.add(nums[n - 1]);

        // i stores the index of the most recently discovered leader.
        // Because i starts at the rightmost position, nums[i] is the maximum
        // among all elements already visited from the right.
        int i = n - 1;

        // Scan the remaining elements in reverse order. This avoids comparing
        // every pair of elements and requires only one pass through the array.
        for (int j = i - 1; j >= 0; j--) {

            // nums[j] can be added as a leader if it is not smaller than the
            // maximum element currently present in the suffix on its right.
            if (nums[j] >= nums[i]) {
                // It is a leader, but insertion must happen at the beginning
                // because the array is being scanned backward.
                leaders.addFirst(nums[j]);

                // Update i so future comparisons use nums[j] as the newly
                // updated right-side maximum.
                i = j;
            }
        }

        // The ArrayList now contains leaders in their original left-to-right
        // order, not the order in which they were discovered.
        System.out.println(leaders);

    }

}
