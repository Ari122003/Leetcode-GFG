package Arrays;

public class Kadanes_Algorithm {
    public static void main(String[] args) {

        /*
         * PROBLEM:
         * Given an integer array containing positive, negative, and zero values,
         * find the maximum possible sum of a contiguous subarray.
         *
         * A subarray is a continuous portion of the original array.
         *
         * Example:
         * nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
         *
         * Maximum Sum Subarray:
         * [4, -1, 2, 1]
         *
         * Maximum Sum:
         * 4 + (-1) + 2 + 1 = 6
         *
         * CONSTRAINTS:
         * - The array can contain positive, negative, and zero values.
         * - The subarray must contain contiguous elements.
         * - At least one element must be selected.
         * - The maximum subarray sum can be negative if all elements are negative.
         *
         * APPROACH:
         * Use Kadane's Algorithm to find the maximum subarray sum in O(n) time.
         *
         * 1. Initialize sum = 0 to maintain the sum of the current subarray.
         * 2. Initialize maxSum = Integer.MIN_VALUE to track the maximum
         * subarray sum found so far.
         * 3. Traverse the array and add each element to the current sum.
         * 4. Update maxSum whenever the current sum becomes greater than
         * the previously recorded maximum.
         * 5. If the current sum becomes negative, reset it to 0 because
         * a negative sum cannot help maximize a future subarray sum.
         * 6. Continue until all elements have been processed.
         *
         * SPECIAL ALGORITHM:
         * Kadane's Algorithm (Dynamic Programming / Greedy Approach).
         *
         * The algorithm makes a local decision at every position:
         * - Continue the existing subarray if its sum is useful.
         * - Discard the current subarray if its sum becomes negative.
         *
         * This works because adding a negative accumulated sum to a future
         * subarray can only decrease that subarray's sum.
         *
         * DATA STRUCTURES USED:
         * - int[] : Stores the input array.
         * - sum : Maintains the current subarray sum.
         * - maxSum : Stores the maximum subarray sum found so far.
         *
         * No additional data structure is required.
         *
         * TIME COMPLEXITY:
         * - The array is traversed exactly once.
         * - Each iteration performs constant-time operations.
         * - Overall: O(n)
         *
         * SPACE COMPLEXITY:
         * - O(1) auxiliary space because only two variables are used
         * regardless of the input size.
         */

        int[] nums = new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

        int n = nums.length;

        // sum maintains the sum of the current subarray.
        // maxSum stores the maximum subarray sum found so far.
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        /*
         * Traverse the array and calculate the maximum subarray sum.
         *
         * At every index, extend the current subarray by including
         * the current element.
         */
        for (int i = 0; i < n; i++) {

            // Add the current element to the running subarray sum.
            sum += nums[i];

            // Update the maximum sum whenever a larger subarray sum is found.
            maxSum = Math.max(sum, maxSum);

            /*
             * If the current subarray sum becomes negative, discard it
             * and start considering a new subarray from the next element.
             *
             * A negative running sum would only decrease the sum of
             * any future subarray.
             */
            if (sum < 0) {
                sum = 0;
            }
        }

        System.out.println(maxSum);

        /*
         * DRY RUN:
         *
         * Input:
         * [-2, 1, -3, 4, -1, 2, 1, -5, 4]
         *
         * Initially:
         * sum = 0
         * maxSum = Integer.MIN_VALUE
         *
         * i = 0, nums[i] = -2
         * sum = 0 + (-2) = -2
         * maxSum = -2
         * sum < 0, so reset sum = 0
         *
         * i = 1, nums[i] = 1
         * sum = 0 + 1 = 1
         * maxSum = 1
         *
         * i = 2, nums[i] = -3
         * sum = 1 + (-3) = -2
         * maxSum = 1
         * sum < 0, so reset sum = 0
         *
         * i = 3, nums[i] = 4
         * sum = 0 + 4 = 4
         * maxSum = 4
         *
         * i = 4, nums[i] = -1
         * sum = 4 + (-1) = 3
         * maxSum = 4
         *
         * i = 5, nums[i] = 2
         * sum = 3 + 2 = 5
         * maxSum = 5
         *
         * i = 6, nums[i] = 1
         * sum = 5 + 1 = 6
         * maxSum = 6
         *
         * i = 7, nums[i] = -5
         * sum = 6 + (-5) = 1
         * maxSum = 6
         *
         * i = 8, nums[i] = 4
         * sum = 1 + 4 = 5
         * maxSum = 6
         *
         * FINAL RESULT:
         * Maximum Sum = 6
         *
         * Maximum Sum Subarray:
         * [4, -1, 2, 1]
         *
         * Note:
         * This implementation returns the maximum sum, not the actual
         * subarray elements.
         */
    }
}