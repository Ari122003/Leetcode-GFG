package Pattern_Wise_Problems.Two_Pointer;

import java.util.Arrays;

public class Sort_0_1_2 {

    /*
     * PROBLEM:
     * Given an array containing only 0s, 1s, and 2s, sort the array
     * in ascending order without using any built-in sorting algorithm.
     *
     * Example:
     * nums = [2, 0, 2, 1, 1, 0, 1, 2, 0, 2, 1, 0]
     *
     * Output:
     * [0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2]
     *
     * CONSTRAINTS:
     * - The array contains only three distinct values: 0, 1, and 2.
     * - The sorting must be performed in-place.
     * - No additional array should be used.
     *
     * APPROACH:
     * Use three pointers: left, mid, and right.
     *
     * 1. left points to the position where the next 0 should be placed.
     * 2. mid points to the current element being examined.
     * 3. right points to the position where the next 2 should be placed.
     *
     * Traverse the array while mid <= right:
     *
     * - If nums[mid] == 0:
     * Swap nums[mid] with nums[left].
     * Increment both left and mid because the swapped elements
     * are now in their correct regions.
     *
     * - If nums[mid] == 1:
     * Increment mid because 1 is already in its correct region.
     *
     * - If nums[mid] == 2:
     * Swap nums[mid] with nums[right].
     * Decrement right because 2 is placed in its correct region.
     * Do not increment mid because the swapped element has not
     * been examined yet.
     *
     * SPECIAL ALGORITHM:
     * Dutch National Flag Algorithm.
     *
     * It divides the array into three regions:
     *
     * [0 ... left-1] -> All 0s
     * [left ... mid-1] -> All 1s
     * [mid ... right] -> Unsorted elements
     * [right+1 ... n-1] -> All 2s
     *
     * As the algorithm progresses, the unsorted region keeps shrinking
     * until the entire array is sorted.
     *
     * DATA STRUCTURES USED:
     * - int[] : Stores the input array.
     * - Three integer pointers (left, mid, right) to maintain
     * the boundaries of the three regions.
     *
     * TIME COMPLEXITY:
     * - Each element is examined at most once.
     * - Every iteration moves at least one pointer.
     * - Overall: O(n)
     *
     * SPACE COMPLEXITY:
     * - O(1) auxiliary space.
     * - Sorting is performed in-place without an additional array.
     */

    // Swaps the elements at the given indices.
    static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {

        int[] nums = new int[] { 2, 0, 2, 1, 1, 0, 1, 2, 0, 2, 1, 0 };

        int n = nums.length;

        /*
         * Initialize three pointers:
         *
         * left = 0 -> Boundary for placing 0s.
         * mid = 0 -> Current element being examined.
         * right = n - 1 -> Boundary for placing 2s.
         *
         * Initially, the entire array belongs to the unsorted region.
         */
        int left = 0, mid = 0, right = n - 1;

        /*
         * Process elements until the unsorted region becomes empty.
         *
         * The loop continues while mid <= right because every element
         * between mid and right is yet to be examined.
         */
        while (mid <= right) {

            if (nums[mid] == 0) {

                /*
                 * If the current element is 0:
                 * Swap it with the element at left.
                 *
                 * Increment left because the 0 is now placed correctly.
                 * Increment mid because the current position is processed.
                 */
                swap(nums, left, mid);
                left++;
                mid++;

            } else if (nums[mid] == 1) {

                /*
                 * If the current element is 1:
                 * It already belongs to the middle region.
                 * Simply increment mid to examine the next element.
                 */
                mid++;

            } else {

                /*
                 * If the current element is 2:
                 * Swap it with the element at right.
                 *
                 * Decrement right because the 2 is now placed correctly
                 * at the end of the array.
                 *
                 * Do not increment mid because the element received
                 * from the right has not been examined yet.
                 */
                swap(nums, mid, right);
                right--;
            }
        }

        System.out.println(Arrays.toString(nums));

        /*
         * DRY RUN:
         *
         * Input:
         * [2, 0, 2, 1, 1, 0, 1, 2, 0, 2, 1, 0]
         *
         * Initially:
         * left = 0, mid = 0, right = 11
         *
         * Step 1:
         * nums[mid] = 2
         * Swap nums[0] and nums[11].
         * Array = [0, 0, 2, 1, 1, 0, 1, 2, 0, 2, 1, 2]
         * right = 10
         *
         * Step 2:
         * nums[mid] = 0
         * Swap nums[0] and nums[0].
         * left = 1, mid = 1
         *
         * Step 3:
         * nums[mid] = 0
         * Swap nums[1] and nums[1].
         * left = 2, mid = 2
         *
         * Step 4:
         * nums[mid] = 2
         * Swap nums[2] and nums[10].
         * Array = [0, 0, 1, 1, 1, 0, 1, 2, 0, 2, 2, 2]
         * right = 9
         *
         * Step 5:
         * nums[mid] = 1
         * mid = 3
         *
         * Step 6:
         * nums[mid] = 1
         * mid = 4
         *
         * Step 7:
         * nums[mid] = 1
         * mid = 5
         *
         * Step 8:
         * nums[mid] = 0
         * Swap nums[2] and nums[5].
         * Array = [0, 0, 0, 1, 1, 1, 1, 2, 0, 2, 2, 2]
         * left = 3, mid = 6
         *
         * Step 9:
         * nums[mid] = 1
         * mid = 7
         *
         * Step 10:
         * nums[mid] = 2
         * Swap nums[7] and nums[9].
         * Both values are 2, so the array remains unchanged.
         * right = 8
         *
         * Step 11:
         * nums[mid] = 0
         * Swap nums[3] and nums[8].
         * Array = [0, 0, 0, 0, 1, 1, 1, 2, 1, 2, 2, 2]
         * left = 4, mid = 8
         *
         * Step 12:
         * nums[mid] = 1
         * mid = 9
         *
         * Now mid > right, so the loop terminates.
         *
         * FINAL SORTED ARRAY:
         * [0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2]
         */
    }
}