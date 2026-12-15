package Pattern_Wise_Problems.Two_Pointer;

import java.util.Arrays;

/*
 * Problem: Three Sum Less Than Target
 *
 * Introduction:
 * Given an integer array 'arr' and an integer 'sum', count the total
 * number of triplets (i, j, k) such that:
 *
 *     i < j < k
 *     arr[i] + arr[j] + arr[k] < sum
 *
 * Each triplet is identified by its indices. Therefore, triplets
 * containing duplicate values are counted separately if their indices
 * are different.
 *
 * Constraints / Assumptions:
 * 1. The array must contain at least 3 elements.
 * 2. The array can contain positive, negative, and zero values.
 * 3. The original array can be unsorted.
 * 4. We need to count all valid index-based triplets.
 *
 *
 * Approach: Sorting + Two Pointer Technique
 *
 * 1. Sort the array in ascending order.
 *
 * 2. Fix one element using the outer loop (i).
 *
 * 3. Initialize two pointers:
 *      left  = i + 1
 *      right = n - 1
 *
 * 4. Calculate the sum of the three selected elements.
 *
 * 5. If the calculated sum is less than the target:
 *      - All elements between left and right can form valid triplets
 *        with the fixed element and arr[left].
 *      - Therefore, add (right - left) to the count.
 *      - Move left forward to explore other possible triplets.
 *
 * 6. If the calculated sum is greater than or equal to the target:
 *      - The current sum is too large.
 *      - Decrease right to obtain a smaller value.
 *
 * 7. Repeat until left and right meet.
 *
 * 8. Move the fixed pointer i forward and repeat the process.
 *
 *
 * Special Algorithm:
 * Two Pointer Technique.
 *
 * The array is sorted first, allowing us to efficiently find and
 * count valid triplets without using three nested loops.
 *
 *
 * Data Structures Used:
 * 1. Integer Array: Stores the input elements.
 * 2. Integer Variables: Maintain the pointers, current sum, and count.
 *
 * No additional data structure is required.
 *
 *
 * Underlying Concept:
 * Sorted Array + Monotonic Property
 *
 * Since the array is sorted in ascending order:
 *
 * If arr[i] + arr[left] + arr[right] < sum,
 *
 * then every element between left and right can also replace
 * arr[right] and produce a valid triplet.
 *
 * This is because:
 *
 * arr[left] <= arr[k] <= arr[right]
 *
 * Therefore, all (right - left) possible pairs are valid.
 *
 *
 * Time Complexity:
 * 1. Sorting: O(n log n)
 * 2. Outer loop: O(n)
 * 3. Two Pointer Traversal: O(n) for each iteration.
 *
 * Overall Time Complexity: O(n^2)
 *
 * Space Complexity:
 * O(1) auxiliary space for the two-pointer traversal.
 * Sorting may require additional implementation-dependent stack space.
 */

public class Three_Sum_Less_Than_Target {

    public static void main(String[] args) {

        int[] arr = { -2, 0, 1, 3 };
        int sum = 2;

        // Step 1: Sort the array to utilize the Two Pointer Technique.
        Arrays.sort(arr);

        int n = arr.length;

        int count = 0;

        // Step 2: Fix the first element of the triplet.
        for (int i = 0; i <= n - 3; i++) {

            // Step 3: Initialize two pointers for the remaining elements.
            int left = i + 1;
            int right = n - 1;

            // Step 4: Search for valid triplets using two pointers.
            while (left < right) {

                int s = arr[i] + arr[left] + arr[right];

                if (s < sum) {

                    /*
                     * Since the array is sorted and the current sum
                     * is less than the target, every element between
                     * left + 1 and right will also form a valid triplet
                     * with arr[i] and arr[left].
                     *
                     * Number of valid pairs = right - left.
                     *
                     * Count all these triplets at once instead of
                     * checking each combination individually.
                     */
                    count += right - left;

                    // Move left forward to explore other combinations.
                    left++;

                } else {

                    /*
                     * The current sum is greater than or equal to
                     * the target.
                     *
                     * Decrease right to obtain a smaller element
                     * and potentially produce a valid triplet.
                     */
                    right--;

                }
            }
        }

        // Step 5: Print the total number of valid triplets.
        System.out.println(count);

    }

}