package Pattern_Wise_Problems.Two_Pointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Three_Sum {
    public static void main(String[] args) {

        /*
         * PROBLEM:
         * Given an integer array and a target value, find all unique triplets
         * [a, b, c] such that:
         *
         * a + b + c = target
         *
         * Each triplet must contain three different indices, and duplicate
         * triplets should not be included in the result.
         *
         * Example:
         * nums = [-1, 0, 1, 2, -1, -4], target = 0
         *
         * Valid unique triplets:
         * [-1, -1, 2]
         * [-1, 0, 1]
         *
         * CONSTRAINTS:
         * - The array can contain positive, negative, and zero values.
         * - Three different elements must be selected.
         * - Duplicate triplets are not allowed.
         * - The input array may contain duplicate values.
         *
         * APPROACH:
         * 1. Sort the array so that the two-pointer technique can be applied.
         * 2. Fix one element using index 'i'.
         * 3. Use two pointers:
         * 'j' starts immediately after 'i'.
         * 'k' starts from the last index.
         * 4. Calculate nums[i] + nums[j] + nums[k].
         * 5. If the sum equals target, store the triplet.
         * 6. If the sum is smaller than target, increase 'j' to increase the sum.
         * 7. If the sum is greater than target, decrease 'k' to decrease the sum.
         * 8. Skip duplicate values for all three positions to avoid duplicate triplets.
         *
         * SPECIAL ALGORITHM:
         * Two-Pointer Technique.
         *
         * After sorting, if the current sum is too small, moving 'j' to the
         * right increases the sum. If the current sum is too large, moving
         * 'k' to the left decreases the sum.
         *
         * DATA STRUCTURES USED:
         * - int[] : Stores the input array.
         * - List<List<Integer>> : Stores all unique triplets.
         * - ArrayList : Dynamic list implementation used for the result.
         *
         * TIME COMPLEXITY:
         * - Sorting: O(n log n)
         * - Outer loop + two-pointer traversal: O(n²)
         * - Overall: O(n²)
         *
         * SPACE COMPLEXITY:
         * - O(1) auxiliary space excluding the output list.
         * - The result list requires O(m) space, where m is the number of
         * triplets stored.
         */

        int[] nums = new int[] { -1, 0, 1, 2, -1, -4 };
        int target = 0;

        // Sort the array to enable the two-pointer technique and make duplicate
        // values adjacent.
        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();

        int n = nums.length;

        /*
         * Fix nums[i] as the first element of the triplet.
         * The remaining two elements are searched using the two-pointer technique.
         *
         * We stop at n - 3 because at least two elements must remain after i.
         */
        for (int i = 0; i <= n - 3; i++) {

            // Skip duplicate values of the first element to avoid duplicate triplets.
            if (i != 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int j = i + 1;
            int k = n - 1;

            /*
             * Search for the remaining two elements using two pointers.
             *
             * Since the array is sorted:
             * - sum < target -> move j forward to increase the sum.
             * - sum > target -> move k backward to decrease the sum.
             * - sum == target -> store the triplet and move both pointers.
             */
            while (j < k) {

                int sum = nums[i] + nums[j] + nums[k];

                if (sum == target) {

                    // A valid triplet has been found.
                    ans.add(List.of(nums[i], nums[j], nums[k]));

                    j++;
                    k--;

                    /*
                     * Skip duplicate values at j so that the same triplet
                     * is not added again.
                     */
                    while (j < k && nums[j] == nums[j - 1]) {
                        j++;
                    }

                    /*
                     * Skip duplicate values at k for the same reason.
                     */
                    while (j < k && nums[k] == nums[k + 1]) {
                        k--;
                    }
                }

                else if (sum < target) {

                    // The sum is too small, so move j right to increase the sum.
                    j++;

                } else {

                    // The sum is too large, so move k left to decrease the sum.
                    k--;
                }
            }
        }

        /*
         * DRY RUN:
         *
         * Input:
         * nums = [-1, 0, 1, 2, -1, -4]
         * target = 0
         *
         * After sorting:
         * [-4, -1, -1, 0, 1, 2]
         *
         * i = 0 -> nums[i] = -4
         * j = 1, k = 5
         * sum = -4 + (-1) + 2 = -3
         * sum < 0 -> move j
         *
         * Continue moving j until:
         *
         * i = 1 -> nums[i] = -1
         * j = 2, k = 5
         * sum = -1 + (-1) + 2 = 0
         * Valid triplet -> [-1, -1, 2]
         *
         * Move j and k:
         * j = 3, k = 4
         * sum = -1 + 0 + 1 = 0
         * Valid triplet -> [-1, 0, 1]
         *
         * Move j and k again:
         * j = 4, k = 3
         * j < k is false, so this iteration ends.
         *
         * i = 2 -> nums[i] = -1
         * This value is the same as nums[i - 1], so it is skipped
         * to prevent duplicate triplets.
         *
         * Final result:
         * [[-1, -1, 2], [-1, 0, 1]]
         */

        System.out.println(ans);
    }
}