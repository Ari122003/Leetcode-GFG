package Pattern_Wise_Problems.Two_Pointer;

import java.util.Arrays;

/*
 * Problem: Squares of a Sorted Array
 *
 * Given an integer array sorted in non-decreasing order, return an array
 * containing the squares of every element, also sorted in non-decreasing order.
 *
 * Example:
 * Input:  [-9, -4, -1, 0, 3, 10]
 * Output: [0, 1, 9, 16, 81, 100]
 *
 * Constraints:
 * - 1 <= nums.length <= 10^4
 * - -10^4 <= nums[i] <= 10^4
 * - nums is sorted in non-decreasing order.
 *
 * Approach:
 * 1. Find the boundary between negative and non-negative elements.
 * 2. Square every element in the original array.
 * 3. Reverse the squared negative portion because its order becomes descending.
 * 4. Merge the two sorted portions using two pointers.
 * 5. Store the merged result in a separate array.
 *
 * Special Algorithm:
 * - Two Pointer Technique: Used to merge the two sorted portions efficiently.
 * - Merge Technique: Similar to the merging step of Merge Sort.
 *
 * Underlying Concepts:
 * - Squaring negative numbers reverses their relative ordering.
 *   For example: -9, -4, -1 becomes 81, 16, 1.
 * - The non-negative portion remains sorted after squaring.
 * - Reversing the squared negative portion makes both portions sorted.
 * - Merging two sorted portions produces one completely sorted array.
 *
 * Data Structures Used:
 * - Integer Array: Stores the input elements and their squares.
 * - Auxiliary Integer Array: Stores the final merged sorted result.
 *
 * Time Complexity:
 * - Finding the negative boundary: O(N)
 * - Squaring all elements: O(N)
 * - Reversing the negative portion: O(N)
 * - Merging both portions: O(N)
 * - Overall Time Complexity: O(N)
 *
 * Space Complexity:
 * - Auxiliary array: O(N)
 * - Reverse operation: O(1) auxiliary space.
 * - Overall Auxiliary Space Complexity: O(N)
 */

public class Squares_of_sorted_array {

    /*
     * Reverses the elements of an array within the given range.
     *
     * Uses the Two Pointer Technique:
     * - One pointer starts from the beginning.
     * - Another pointer starts from the end.
     * - Swap elements and move both pointers towards the center.
     *
     * Time Complexity: O(K), where K is the range length.
     * Space Complexity: O(1).
     */
    public static void reverseArray(int[] arr, int start, int end) {
        if (arr == null || start < 0 || end >= arr.length || start >= end) {
            return;
        }

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        int[] nums = new int[] { -9, -4, -1, 0, 3, 10 };

        int n = nums.length;

        // Find the boundary between negative and non-negative elements.
        // 'neg' stores the index of the last negative element.
        // If no negative element exists, it remains -1.

        int neg = -1;

        while (neg < n - 1 && nums[neg + 1] < 0) {

            neg++;
        }

        // Square every element in the original array.
        // The negative portion becomes sorted in descending order,
        // whereas the non-negative portion remains sorted in ascending order.

        for (int i = 0; i < n; i++) {

            nums[i] *= nums[i];
        }

        // Reverse the squared negative portion to convert it into
        // ascending order, making both portions independently sorted.

        if (neg > 0) {

            reverseArray(nums, 0, neg);
        }

        // Handle edge cases:
        // 1. neg == -1: No negative elements exist.
        // 2. neg == n - 1: All elements are negative.
        //
        // In both cases, squaring and the required reversal (if needed)
        // already produce a completely sorted array.

        if (neg == -1 || neg == n - 1) {
            System.out.println(Arrays.toString(nums));
            return;
        }

        // Merge the two sorted portions using the Two Pointer Technique.
        //
        // First portion: nums[0 ... neg]
        // Second portion: nums[neg + 1 ... n - 1]
        //
        // Compare the elements at both pointers and insert the smaller
        // element into the auxiliary array.
        //
        // i -> Traverses the squared negative portion.
        // j -> Traverses the squared non-negative portion.
        // p -> Tracks the next available position in the result array.

        int i = 0, j = neg + 1;

        int[] ans = new int[n];

        int p = 0;

        while (i <= neg && j < n) {

            if (nums[i] <= nums[j]) {
                ans[p] = nums[i];
                i++;
            } else {
                ans[p] = nums[j];
                j++;
            }

            p++;
        }

        // Copy any remaining elements from the first portion.
        // This is necessary when the second portion gets exhausted first.

        while (i <= neg) {
            ans[p] = nums[i];
            i++;
            p++;
        }

        // Copy any remaining elements from the second portion.
        // This is necessary when the first portion gets exhausted first.

        while (j < n) {
            ans[p] = nums[j];
            j++;
            p++;
        }

        // Print the final sorted array containing the squares
        // of all elements from the original input array.

        System.out.println(Arrays.toString(ans));

    }

}