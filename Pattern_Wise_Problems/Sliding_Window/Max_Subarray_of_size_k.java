/*
 * Problem: Maximum Sum Subarray of Size K
 *
 * Introduction:
 * Given an integer array arr[] and an integer k, find the maximum sum
 * of any contiguous subarray of exactly size k.
 *
 * Example:
 * Input:  arr = {100, 200, 300, 400}, k = 2
 * Output: 700
 *
 * Explanation:
 * Possible subarrays of size 2:
 * {100, 200} -> 300
 * {200, 300} -> 500
 * {300, 400} -> 700
 *
 * Maximum sum = 700
 *
 * Constraints:
 * 1. 1 <= k <= arr.length
 * 2. The subarray must contain exactly k consecutive elements.
 * 3. The array contains integer values.
 *
 * Approach: Sliding Window (Fixed Size)
 *
 * 1. Initialize two pointers:
 *    - left = 0
 *    - right = k - 1
 *
 * 2. Calculate the sum of the first window containing k elements.
 *
 * 3. Traverse the array using a while loop:
 *    - Update maxSum using the current window sum.
 *    - Remove the element at the left pointer from currSum.
 *    - Move both pointers one position forward.
 *    - Add the new element entering the window to currSum.
 *
 * 4. Repeat until the right pointer reaches the end of the array.
 *
 * Special Algorithm:
 * Fixed-Size Sliding Window Technique.
 *
 * Underlying Concept:
 * Instead of recalculating the sum of every subarray from scratch,
 * reuse the previous window's sum.
 *
 * When sliding the window:
 *    New Window Sum = Previous Window Sum
 *                     - Outgoing Element
 *                     + Incoming Element
 *
 * This avoids redundant calculations and improves efficiency.
 *
 * Data Structures Used:
 * 1. Integer Array: Stores the input elements.
 * 2. Variables:
 *    - left and right: Maintain window boundaries.
 *    - currSum: Stores the current window sum.
 *    - maxSum: Stores the maximum sum encountered.
 *
 * Time Complexity: O(N)
 * - Calculating the initial window sum takes O(K).
 * - Sliding through the remaining elements takes O(N-K).
 * - Overall: O(K + N-K) = O(N).
 *
 * Space Complexity: O(1)
 * - Only a constant number of variables are used.
 * - No additional data structure is required.
 */

public class Max_Subarray_of_size_k {

    public static void main(String[] args) {

        int[] arr = { 100, 200, 300, 400 };

        int k = 2;

        int left = 0, right = k - 1;

        int maxSum = Integer.MIN_VALUE;

        int n = arr.length;

        // Step 1: Calculate the sum of the initial window of size K.
        int currSum = 0;

        for (int i = left; i <= right; i++) {
            currSum += arr[i];
        }

        // Step 2: Slide the fixed-size window across the array.
        while (right < n) {

            // Update the maximum sum using the current window.
            maxSum = Math.max(maxSum, currSum);

            // Remove the outgoing element and shift the window forward.
            currSum -= arr[left];

            left++;
            right++;

            // Add the incoming element to maintain a window of size K.
            if (right < n) {
                currSum += arr[right];
            }

        }

        System.out.println(maxSum);

    }

}