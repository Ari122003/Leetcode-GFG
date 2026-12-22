/*
 * Problem: Maximum Consecutive Ones After K Flips
 *
 * Introduction:
 * Given a binary array nums[] containing only 0s and 1s, and an integer k,
 * find the maximum number of consecutive 1s that can be obtained by
 * flipping at most k zeros into ones.
 *
 * A flip operation changes:
 *     0 -> 1
 *
 * Example:
 * Input:
 * nums = {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1}
 * k = 3
 *
 * Output: 10
 *
 * Explanation:
 * We can flip at most 3 zeros into ones.
 * The objective is to find the longest contiguous subarray
 * containing at most k zeros.
 *
 * ------------------------------------------------------------
 * Constraints:
 * ------------------------------------------------------------
 * 1. nums[i] can only be 0 or 1.
 * 2. 0 <= k <= nums.length.
 * 3. The subarray must be contiguous.
 * 4. We can flip at most k zeros.
 *
 * ------------------------------------------------------------
 * Approach: Variable Size Sliding Window
 * ------------------------------------------------------------
 *
 * We maintain a sliding window using two pointers:
 *
 *     low  -> Starting index of the window.
 *     high -> Ending index of the window.
 *
 * The window is valid when the number of zeros inside it
 * is less than or equal to k.
 *
 * Steps:
 *
 * 1. Expand the window by moving high towards the right.
 *
 * 2. Whenever nums[high] == 0, increment zeroFreq because
 *    we have encountered another zero in the current window.
 *
 * 3. If zeroFreq <= k, the current window is valid.
 *    Calculate its length using:
 *
 *        high - low + 1
 *
 *    Update maxOnes with the maximum valid window length.
 *
 * 4. If zeroFreq > k, the window becomes invalid because
 *    it contains more zeros than we are allowed to flip.
 *
 * 5. Shrink the window from the left by moving low forward.
 *    If the outgoing element is zero, decrement zeroFreq.
 *
 * 6. Continue shrinking until zeroFreq <= k.
 *
 * 7. Repeat until high reaches the end of the array.
 *
 * ------------------------------------------------------------
 * Special Algorithm:
 * ------------------------------------------------------------
 * Variable Size Sliding Window (Two Pointers).
 *
 * The window dynamically expands and shrinks depending on
 * whether the number of zeros exceeds the allowed limit k.
 *
 * ------------------------------------------------------------
 * Data Structures Used:
 * ------------------------------------------------------------
 * 1. Integer Array:
 *    Stores the binary input elements.
 *
 * 2. Two Integer Pointers (low and high):
 *    Maintain the boundaries of the sliding window.
 *
 * 3. Integer Counter (zeroFreq):
 *    Tracks the number of zeros inside the current window.
 *
 * 4. Integer Variable (maxOnes):
 *    Stores the maximum valid window length found so far.
 *
 * No additional data structure is required.
 *
 * ------------------------------------------------------------
 * Underlying Concept:
 * ------------------------------------------------------------
 * Instead of actually flipping zeros into ones, we calculate
 * the longest subarray containing at most k zeros.
 *
 * Since every zero can be flipped into one, a window containing
 * at most k zeros represents a valid sequence of consecutive ones
 * after performing the allowed flip operations.
 *
 * We only maintain the count of zeros rather than modifying
 * the original array.
 *
 * ------------------------------------------------------------
 * Complexity Analysis:
 * ------------------------------------------------------------
 *
 * Time Complexity: O(N)
 *
 * Both pointers traverse the array from left to right.
 * Each element is added to the window at most once and removed
 * from the window at most once.
 *
 * Therefore, the total number of operations is linear.
 *
 * Space Complexity: O(1)
 *
 * Only a constant number of variables are used.
 * No additional data structure is required.
 */

public class Maximum_Consecutive_ones_after_k_flips {

    public static void main(String[] args) {

        int[] nums = new int[] { 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1 };
        int k = 3;

        int maxOnes = 0;

        // Tracks the number of zeros present in the current window.
        int zeroFreq = 0;

        // Initialize the sliding window boundaries.
        int low = 0, high = 0;

        int n = nums.length;

        while (high < n) {

            // Expand the window by including the element at high.
            // Increment zeroFreq only when the incoming element is zero.
            if (nums[high] == 0) {
                zeroFreq++;
            }

            // A valid window contains at most k zeros.
            // Therefore, all zeros can be flipped to obtain consecutive ones.
            if (zeroFreq <= k) {
                maxOnes = Math.max(maxOnes, high - low + 1);
            }

            // If the window contains more than k zeros, it becomes invalid.
            // Shrink it from the left until the number of zeros is within
            // the allowed limit again.
            while (zeroFreq > k) {

                // Remove the outgoing element from the current window.
                int toRemove = nums[low];

                // If the removed element was zero, update the zero counter.
                if (toRemove == 0) {
                    zeroFreq--;
                }

                low++;
            }

            // Move high forward to expand the window in the next iteration.
            high++;

        }

        System.out.println(maxOnes);
    }

}