package Pattern_Wise_Problems.Two_Pointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Four_Sum {
    public static void main(String[] args) {

        /*
         * PROBLEM:
         * Given an integer array and a target value, find all unique quadruplets
         * [a, b, c, d] such that:
         *
         * a + b + c + d = target
         *
         * Each quadruplet must contain elements from four different indices.
         * Duplicate quadruplets should not appear in the result.
         *
         * Example:
         * nums = [1, 0, -1, 0, -2, 2]
         * target = 0
         *
         * Valid unique quadruplets:
         * [-2, -1, 1, 2]
         * [-2, 0, 0, 2]
         * [-1, 0, 0, 1]
         *
         * CONSTRAINTS:
         * - The array can contain positive, negative, and zero values.
         * - Four elements must be selected from different indices.
         * - Duplicate values may exist in the input array.
         * - Duplicate quadruplets are not allowed.
         * - The sum can exceed the range of int, so long is used for calculation.
         *
         * APPROACH:
         * 1. Sort the array to make duplicate elements adjacent and enable
         * the two-pointer technique.
         * 2. Fix the first element using index 'i'.
         * 3. Fix the second element using index 'j'.
         * 4. Use two pointers:
         * 'left' starts immediately after j.
         * 'right' starts from the last index.
         * 5. Calculate the sum of all four selected elements.
         * 6. If sum == target, store the quadruplet and move both pointers.
         * 7. If sum < target, move left forward to increase the sum.
         * 8. If sum > target, move right backward to decrease the sum.
         * 9. Skip duplicate values at all four positions to avoid
         * generating duplicate quadruplets.
         *
         * SPECIAL ALGORITHM:
         * Sorting + Two-Pointer Technique.
         *
         * The first two elements are fixed using nested loops.
         * The remaining two elements are searched using two pointers.
         *
         * Since the array is sorted:
         * - Moving left forward increases the possible sum.
         * - Moving right backward decreases the possible sum.
         *
         * DATA STRUCTURES USED:
         * - int[] : Stores the input array.
         * - List<List<Integer>> : Stores all unique quadruplets.
         * - ArrayList : Dynamic list implementation used for the result.
         *
         * TIME COMPLEXITY:
         * - Sorting: O(n log n)
         * - First loop: O(n)
         * - Second loop: O(n)
         * - Two-pointer traversal: O(n)
         *
         * Overall Time Complexity: O(n³)
         *
         * SPACE COMPLEXITY:
         * - O(1) auxiliary space excluding the output list.
         * - Result list requires O(m) space, where m is the number
         * of unique quadruplets.
         */

        int[] nums = new int[] { 1, 0, -1, 0, -2, 2 };
        int target = 0;

        int n = nums.length;

        // Sort the array so that duplicate values become adjacent
        // and the two-pointer technique can be applied.
        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();

        /*
         * Fix the first element using index i.
         *
         * We stop at n - 4 because at least three elements must remain
         * after selecting the first element.
         */
        for (int i = 0; i <= n - 4; i++) {

            // Skip duplicate first elements to avoid duplicate quadruplets.
            if (i != 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            /*
             * Fix the second element using index j.
             *
             * We stop at n - 3 because at least two elements must remain
             * for the two-pointer search.
             */
            for (int j = i + 1; j <= n - 3; j++) {

                // Skip duplicate second elements for the current first element.
                if (j != i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                // Initialize two pointers to search for the remaining
                // two elements of the quadruplet.
                int left = j + 1;
                int right = n - 1;

                /*
                 * Search for the remaining two elements using two pointers.
                 *
                 * Since the array is sorted:
                 * - sum < target -> move left forward.
                 * - sum > target -> move right backward.
                 * - sum == target -> store the quadruplet and move both pointers.
                 */
                while (left < right) {

                    /*
                     * Use long to prevent integer overflow when adding
                     * four potentially large integer values.
                     */
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];

                    if (sum == target) {

                        // A valid quadruplet has been found.
                        ans.add(List.of(nums[i], nums[j], nums[left], nums[right]));

                        left++;
                        right--;

                        /*
                         * Skip duplicate values at left so that the same
                         * quadruplet is not generated again.
                         */
                        while (left < right && nums[left] == nums[left - 1]) {
                            left++;
                        }

                        /*
                         * Skip duplicate values at right for the same reason.
                         */
                        while (right > left && nums[right] == nums[right + 1]) {
                            right--;
                        }

                    } else if (sum < target) {

                        // The sum is smaller than the target.
                        // Move left forward to increase the sum.
                        left++;

                    } else {

                        // The sum is greater than the target.
                        // Move right backward to decrease the sum.
                        right--;
                    }
                }
            }
        }

        System.out.println(ans);

        /*
         * DRY RUN:
         *
         * Input:
         * nums = [1, 0, -1, 0, -2, 2]
         * target = 0
         *
         * After sorting:
         * [-2, -1, 0, 0, 1, 2]
         *
         * i = 0 -> nums[i] = -2
         *
         * j = 1 -> nums[j] = -1
         * left = 2, right = 5
         *
         * sum = -2 + (-1) + 0 + 2 = -1
         * sum < 0 -> left++
         *
         * left = 3, right = 5
         * sum = -2 + (-1) + 0 + 2 = -1
         * sum < 0 -> left++
         *
         * left = 4, right = 5
         * sum = -2 + (-1) + 1 + 2 = 0
         *
         * Valid quadruplet:
         * [-2, -1, 1, 2]
         *
         * Move both pointers:
         * left = 5, right = 4
         * Loop ends.
         *
         * j = 2 -> nums[j] = 0
         * left = 3, right = 5
         *
         * sum = -2 + 0 + 0 + 2 = 0
         *
         * Valid quadruplet:
         * [-2, 0, 0, 2]
         *
         * Move both pointers:
         * left = 4, right = 4
         * Loop ends.
         *
         * i = 1 -> nums[i] = -1
         *
         * j = 2 -> nums[j] = 0
         * left = 3, right = 5
         *
         * sum = -1 + 0 + 0 + 2 = 1
         * sum > 0 -> right--
         *
         * left = 3, right = 4
         * sum = -1 + 0 + 0 + 1 = 0
         *
         * Valid quadruplet:
         * [-1, 0, 0, 1]
         *
         * Remaining iterations do not produce any new valid quadruplets.
         *
         * FINAL RESULT:
         * [
         * [-2, -1, 1, 2],
         * [-2, 0, 0, 2],
         * [-1, 0, 0, 1]
         * ]
         */
    }
}