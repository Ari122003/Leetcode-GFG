package Hash_Set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Three_Sum {
    public static void main(String[] args) {

        /*
         * PROBLEM:
         * Given an integer array and a target value, find all unique triplets
         * whose sum is equal to the target.
         *
         * a + b + c = target
         *
         * Each triplet must contain elements from three different indices.
         * Duplicate triplets should not appear in the final result.
         *
         * Example:
         * nums = [-1, 0, 1, 2, -1, -4]
         * target = 0
         *
         * Valid unique triplets:
         * [-1, -1, 2]
         * [-1, 0, 1]
         *
         * CONSTRAINTS:
         * - The array can contain positive, negative, and zero values.
         * - Three elements must be selected from different indices.
         * - Duplicate values may exist in the input array.
         * - Duplicate triplets are not allowed in the result.
         *
         * APPROACH:
         * 1. Fix the first element using index 'i'.
         * 2. Use another loop with index 'j' to select the second element.
         * 3. Calculate the third required element using:
         *
         * remainder = target - nums[i] - nums[j]
         *
         * 4. Use a HashSet to check whether the required remainder has
         * already appeared among the elements processed for the current i.
         * 5. If the remainder exists, all three elements form a valid triplet.
         * 6. Sort the triplet before inserting it into the result HashSet.
         * 7. Clear the lookup HashSet after completing each outer loop iteration.
         *
         * SPECIAL ALGORITHM:
         * Hashing / Complement Search.
         *
         * Instead of checking every possible third element using another loop,
         * calculate the required third element and search for it in a HashSet.
         *
         * Sorting each triplet ensures that the same combination has the
         * same representation regardless of the order in which it was found.
         *
         * DATA STRUCTURES USED:
         * - int[] : Stores the input array.
         * - HashSet<Integer> : Stores previously visited elements for the
         * current outer loop iteration and provides average O(1) lookup.
         * - HashSet<List<Integer>> : Stores unique triplets and automatically
         * prevents duplicate lists.
         * - ArrayList : Stores the elements of each triplet and converts
         * the final result into a list.
         *
         * TIME COMPLEXITY:
         * - Outer loop: O(n)
         * - Inner loop: O(n)
         * - HashSet insertion and lookup: O(1) average.
         * - Sorting each triplet: O(1), because every triplet contains
         * exactly three elements.
         *
         * Overall Average Time Complexity: O(n²)
         *
         * SPACE COMPLEXITY:
         * - Lookup HashSet: O(n) in the worst case.
         * - Result HashSet: O(m), where m is the number of unique triplets.
         * - Overall: O(n + m), excluding the input array.
         */

        int[] nums = new int[] { -1, 0, 1, 2, -1, -4 };

        int target = 0;

        int n = nums.length;

        Set<List<Integer>> ansSet = new HashSet<>();

        /*
         * This HashSet stores elements that have already been visited
         * in the current inner loop iteration.
         *
         * It helps us check whether the required third element exists
         * without using another nested loop.
         */
        Set<Integer> set = new HashSet<>();

        /*
         * Fix the first element using index i.
         * For every i, search for pairs of remaining elements whose sum
         * equals target - nums[i].
         */
        for (int i = 0; i < n; i++) {

            // Select the second element using index j.
            for (int j = i + 1; j < n; j++) {

                /*
                 * Calculate the required third element.
                 *
                 * nums[i] + nums[j] + remainder = target
                 *
                 * Therefore:
                 * remainder = target - nums[i] - nums[j]
                 */
                int remainder = target - nums[i] - nums[j];

                /*
                 * Check whether the required third element has already
                 * been encountered in the current iteration.
                 *
                 * If it exists, we have found three elements whose sum
                 * equals the target.
                 */
                if (set.contains(remainder)) {

                    /*
                     * Create a list containing the three elements.
                     *
                     * Sort the list so that the same triplet always has
                     * the same ordering, regardless of how it was found.
                     *
                     * HashSet of lists automatically prevents duplicate
                     * triplets because equal lists have equal hash codes.
                     */
                    List<Integer> list = new ArrayList<>(
                            List.of(nums[i], nums[j], remainder));

                    Collections.sort(list);

                    ansSet.add(list);
                }

                /*
                 * Add the current second element to the lookup HashSet.
                 *
                 * This happens after checking the remainder to ensure
                 * that the same index is not used twice in a triplet.
                 */
                set.add(nums[j]);
            }

            /*
             * Clear the lookup HashSet before selecting the next
             * first element.
             *
             * This ensures that only elements belonging to the current
             * outer loop iteration are considered during lookup.
             */
            set.clear();
        }

        /*
         * Convert the result HashSet into an ArrayList.
         *
         * HashSet guarantees uniqueness but does not maintain insertion
         * order. ArrayList allows the result to be printed as a list.
         */
        List<List<Integer>> ans = new ArrayList<>(ansSet);

        System.out.println(ans);

        /*
         * DRY RUN:
         *
         * Input:
         * nums = [-1, 0, 1, 2, -1, -4]
         * target = 0
         *
         * i = 0, nums[i] = -1
         *
         * Initially:
         * set = {}
         *
         * j = 1, nums[j] = 0
         * remainder = 0 - (-1) - 0 = 1
         * 1 is not present in set.
         * Add 0 to set.
         * set = {0}
         *
         * j = 2, nums[j] = 1
         * remainder = 0 - (-1) - 1 = 0
         * 0 exists in set.
         * Valid triplet = [-1, 0, 1]
         * Add it to ansSet.
         * Add 1 to set.
         *
         * j = 4, nums[j] = -1
         * remainder = 0 - (-1) - (-1) = 2
         * 2 is not present in set.
         * Add -1 to set.
         *
         * j = 5, nums[j] = -4
         * remainder = 0 - (-1) - (-4) = 5
         * 5 is not present in set.
         *
         * Clear set before moving to the next i.
         *
         * i = 1, nums[i] = 0
         *
         * j = 2, nums[j] = 1
         * remainder = 0 - 0 - 1 = -1
         * -1 is not present in set.
         * Add 1 to set.
         *
         * j = 4, nums[j] = -1
         * remainder = 0 - 0 - (-1) = 1
         * 1 exists in set.
         * Valid triplet = [0, -1, 1]
         * After sorting = [-1, 0, 1]
         * Already exists in ansSet, so duplicate is prevented.
         *
         * i = 2, nums[i] = 1
         *
         * j = 3, nums[j] = 2
         * remainder = 0 - 1 - 2 = -3
         * -3 is not present in set.
         *
         * Remaining iterations do not produce any new unique triplets.
         *
         * FINAL RESULT:
         * [[-1, 0, 1], [-1, -1, 2]]
         *
         * Note: The order of triplets in the output may vary because
         * HashSet does not guarantee insertion order.
         */
    }
}