package Pattern_Wise_Problems.Hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Two_Sum {

    /*
     * Problem:
     * Given an integer array nums and an integer target, find two different
     * indices whose corresponding values add up to the target.
     *
     * Example:
     * Input:
     * nums = {2, 7, 11, 15}
     * target = 9
     *
     * Output:
     * [1, 0]
     *
     * Because nums[1] + nums[0] = 7 + 2 = 9.
     *
     * Constraints:
     * 1. The array can contain positive, negative, or zero values.
     * 2. Exactly one valid pair is assumed to exist.
     * 3. The same element cannot be used twice.
     * 4. Return the indices of the two elements.
     *
     * Dry Run:
     *
     * nums = {2, 7, 11, 15}, target = 9
     *
     * Initially:
     * map = {}
     *
     * i = 0:
     * nums[0] = 2
     * Required value = target - nums[i]
     * = 9 - 2
     * = 7
     *
     * 7 is not present in the map.
     * Store 2 with its index:
     * map = {2=0}
     *
     * i = 1:
     * nums[1] = 7
     * Required value = 9 - 7 = 2
     *
     * 2 is already present in the map at index 0.
     * Therefore:
     * ans[0] = 1
     * ans[1] = 0
     *
     * Result:
     * [1, 0]
     *
     * Approach:
     * For every element nums[i], calculate the value required to reach
     * the target:
     *
     * required = target - nums[i]
     *
     * Use a HashMap to store previously visited numbers along with their
     * indices.
     *
     * If the required value already exists in the map, we have found
     * the required pair and can return their indices.
     *
     * Otherwise, store the current number and its index in the map.
     *
     * Special Algorithm:
     * This solution uses the Hashing technique.
     * The HashMap provides average O(1) time for containsKey() and get(),
     * allowing the two-sum problem to be solved in a single traversal.
     *
     * Data Structures Used:
     * 1. HashMap<Integer, Integer>
     * - Key -> array element
     * - Value -> index of that element
     *
     * 2. int[] ans
     * - Stores the two indices of the required elements.
     *
     * Time Complexity:
     * O(n) average case because the array is traversed only once and
     * HashMap operations are O(1) on average.
     *
     * Space Complexity:
     * O(n) because the HashMap can store up to n elements.
     */

    public static void main(String[] args) {

        int[] nums = new int[] { 2, 7, 11, 15 };
        int target = 9;

        int[] ans = new int[2];

        Map<Integer, Integer> map = new HashMap<>();

        /*
         * Traverse the array and search for the complement of each element.
         *
         * If target - nums[i] is already present in the map, the two
         * elements add up to the target.
         */
        for (int i = 0; i < nums.length; i++) {

            if (map.containsKey(target - nums[i])) {

                ans[0] = i;
                ans[1] = map.get(target - nums[i]);

                break;
            }

            // Store the current element and its index for future lookups.
            map.put(nums[i], i);
        }

        // Print the indices of the two elements whose sum equals the target.
        System.out.println(Arrays.toString(ans));

    }

}