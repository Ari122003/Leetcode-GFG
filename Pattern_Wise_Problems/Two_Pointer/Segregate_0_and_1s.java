package Pattern_Wise_Problems.Two_Pointer;

import java.util.Arrays;

/*
 * Problem: Segregate 0s and 1s
 *
 * Given a binary array containing only 0s and 1s, rearrange the elements
 * such that all 0s appear before all 1s.
 *
 * The rearrangement must be performed in-place without using an
 * additional array.
 *
 * Example:
 * Input:  [0, 1, 0, 1, 0, 0, 1, 1, 1, 0]
 * Output: [0, 0, 0, 0, 0, 1, 1, 1, 1, 1]
 *
 * Constraints:
 * - 1 <= arr.length <= 10^5
 * - arr[i] can only be 0 or 1.
 *
 * Approach:
 * 1. Initialize two pointers:
 *    - left starts from the beginning of the array.
 *    - right starts from the end of the array.
 *
 * 2. Check the elements at both pointers:
 *    - If left points to 0 and right points to 1, both elements
 *      are already in their correct positions. Move both pointers.
 *
 *    - If both elements are 0, the left element is correctly placed.
 *      Move the left pointer.
 *
 *    - If both elements are 1, the right element is correctly placed.
 *      Move the right pointer.
 *
 *    - Otherwise, left points to 1 and right points to 0.
 *      Swap both elements and continue processing.
 *
 * 3. Continue until both pointers meet or cross each other.
 *
 * Special Algorithm:
 * - Two Pointer Technique.
 * - In-place Partitioning: Rearranges elements without using
 *   an additional array.
 *
 * Underlying Concepts:
 * - All 0s must be positioned on the left side.
 * - All 1s must be positioned on the right side.
 * - Elements already in their correct positions are skipped.
 * - Only misplaced elements need to be swapped.
 *
 * Data Structures Used:
 * - Integer Array: Stores the binary elements.
 * - Two Integer Pointers: Track the left and right boundaries.
 * - Temporary Variable: Used for swapping elements.
 *
 * Time Complexity:
 * - Each pointer moves towards the other pointer.
 * - Every element is processed at most once.
 * - Overall Time Complexity: O(N).
 *
 * Space Complexity:
 * - Rearrangement is performed directly in the original array.
 * - Only a temporary variable is used for swapping.
 * - Overall Auxiliary Space Complexity: O(1).
 */

public class Segregate_0_and_1s {

    public static void main(String[] args) {

        int[] arr = new int[] { 0, 1, 0, 1, 0, 0, 1, 1, 1, 0 };

        // Initialize two pointers at opposite ends of the array.
        // 'left' searches for misplaced 1s from the beginning.
        // 'right' searches for misplaced 0s from the end.

        int left = 0, right = arr.length - 1;

        // Continue processing until both pointers meet or cross.
        // The goal is to place all 0s on the left and all 1s on the right.

        while (left < right) {

            // Case 1: Both elements are already in their correct positions.
            // Move both pointers inward.

            if (arr[left] == 0 && arr[right] == 1) {
                left++;
                right--;
            }

            // Case 2: Left element is 0 and is already correctly placed.
            // Move the left pointer to find the next misplaced element.

            else if (arr[left] == 0 && arr[right] == 0) {
                left++;
            }

            // Case 3: Right element is 1 and is already correctly placed.
            // Move the right pointer to find the next misplaced element.

            else if (arr[left] == 1 && arr[right] == 1) {
                right--;
            }

            // Case 4: Left element is 1 and right element is 0.
            // Both elements are misplaced, so swap them to place
            // 0 on the left side and 1 on the right side.
            // Pointers remain unchanged to process the swapped positions.

            else {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

            }
        }

        // Print the final segregated array.

        System.out.println(Arrays.toString(arr));
    }

}