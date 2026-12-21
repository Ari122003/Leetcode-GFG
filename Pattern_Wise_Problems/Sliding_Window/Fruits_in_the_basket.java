/*
 * Problem: Fruits Into Baskets
 *
 * Introduction:
 * You are given an integer array fruits[], where each element represents
 * the type of fruit available on a particular tree.
 *
 * You have exactly K baskets, and each basket can hold only one type of fruit.
 * You can pick fruits from consecutive trees, but you cannot pick more than
 * K distinct types of fruits.
 *
 * Your task is to find the maximum number of fruits you can collect from
 * a contiguous range of trees.
 *
 * Example:
 * Input:  fruits = {0, 1, 2, 2}, k = 2
 * Output: 3
 *
 * Explanation:
 * The longest valid subarray is {1, 2, 2}.
 * It contains only 2 distinct fruit types and has a length of 3.
 *
 * Constraints:
 * 1. 1 <= fruits.length <= 10^5
 * 2. 1 <= k <= fruits.length
 * 3. 0 <= fruits[i] <= 10^5
 *
 * Approach: Variable Size Sliding Window
 *
 * 1. Maintain two pointers:
 *    - low:  Starting index of the current window.
 *    - high: Ending index of the current window.
 *
 * 2. Use a HashMap to maintain the frequency of each fruit type
 *    inside the current window.
 *
 * 3. Expand the window by moving high and adding the incoming fruit
 *    to the HashMap.
 *
 * 4. If the number of distinct fruit types (map.size()) is <= k,
 *    the current window is valid. Update the maximum window length.
 *
 * 5. If the number of distinct fruit types becomes greater than k,
 *    shrink the window by moving low.
 *
 * 6. While shrinking:
 *    - Decrease the frequency of the outgoing fruit.
 *    - If its frequency becomes zero, remove it from the HashMap.
 *    - Continue shrinking until the window becomes valid again.
 *
 * 7. Repeat until high reaches the end of the array.
 *
 * Special Algorithm:
 * Variable Size Sliding Window with Two Pointers.
 *
 * Data Structures Used:
 * 1. HashMap<Integer, Integer>:
 *    Stores each fruit type as a key and its frequency as a value.
 *    Helps track the number of distinct fruit types and their occurrences.
 *
 * 2. Two Pointers:
 *    low and high define the boundaries of the current sliding window.
 *
 * Underlying Concept:
 * The Sliding Window technique avoids repeatedly calculating the
 * validity of every possible subarray.
 *
 * Instead of generating all subarrays, we dynamically expand and
 * shrink a window while maintaining the condition:
 *
 *     Number of distinct fruit types <= k
 *
 * Since removing elements from the left and adding elements to the
 * right maintains the relative order of the array, the window always
 * represents a contiguous subarray.
 *
 * Time Complexity: O(N)
 * - The high pointer traverses the array once.
 * - The low pointer also traverses the array at most once.
 * - HashMap insertion, deletion and lookup take O(1) average time.
 *
 * Therefore, the overall time complexity is O(N).
 *
 * Space Complexity: O(K)
 * - The HashMap stores at most K distinct fruit types in a valid window.
 * - During expansion, it can temporarily contain K + 1 distinct types.
 * - Therefore, auxiliary space complexity is O(K).
 */

import java.util.HashMap;
import java.util.Map;

public class Fruits_in_the_basket {

    public static void main(String[] args) {

        int[] fruits = { 0, 1, 2, 2 };

        int n = fruits.length;

        // Maximum number of distinct fruit types allowed in the window.
        int k = 2;

        // low and high represent the boundaries of the sliding window.
        int low = 0, high = 0;

        // Stores the maximum length of any valid window found so far.
        int maxTrees = 0;

        /*
         * HashMap maintains the frequency of each fruit type
         * present in the current sliding window.
         *
         * Key -> Fruit type
         * Value -> Frequency of that fruit type
         *
         * Example:
         * {0=1, 1=2}
         *
         * This means the current window contains:
         * 1 occurrence of fruit type 0.
         * 2 occurrences of fruit type 1.
         */
        Map<Integer, Integer> map = new HashMap<>();

        /*
         * Expand the sliding window by moving the high pointer.
         *
         * Each iteration adds one new fruit to the current window.
         */
        while (high < n) {

            // Add the incoming fruit and update its frequency.
            map.put(fruits[high], map.getOrDefault(fruits[high], 0) + 1);

            /*
             * Check whether the current window is valid.
             *
             * map.size() represents the number of distinct fruit types.
             *
             * If map.size() <= k, the current window satisfies
             * the basket constraint.
             *
             * Update the maximum number of trees we can collect.
             */
            if (map.size() <= k) {
                maxTrees = Math.max(maxTrees, high - low + 1);
            }

            /*
             * Shrink the window whenever the number of distinct
             * fruit types exceeds k.
             *
             * Move the low pointer towards high until the window
             * contains at most k distinct fruit types again.
             */
            while (map.size() > k) {

                // Identify the fruit that is leaving the window.
                int fruit = fruits[low];

                // Decrease the frequency of the outgoing fruit.
                map.put(fruit, map.get(fruit) - 1);

                /*
                 * If the frequency becomes zero, that fruit type
                 * no longer exists in the current window.
                 *
                 * Remove its entry from the HashMap so that
                 * map.size() accurately represents distinct types.
                 */
                if (map.get(fruit) == 0) {
                    map.remove(fruit);
                }

                // Move the starting boundary of the window forward.
                low++;
            }

            // Expand the window by moving the ending boundary forward.
            high++;
        }

        // Print the maximum number of fruits collected.
        System.out.println(maxTrees);
    }

}