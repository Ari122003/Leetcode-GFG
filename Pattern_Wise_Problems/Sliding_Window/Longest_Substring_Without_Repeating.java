/*
 * Problem: Longest Substring Without Repeating Characters
 *
 * Introduction:
 * Given a string s, find the length of the longest substring
 * that contains no repeating characters.
 *
 * A substring is a contiguous sequence of characters within a string.
 *
 * Example:
 * Input:  s = "abccbaea"
 * Output: 3
 *
 * Explanation:
 * The longest substrings without repeating characters include:
 * "abc", "cba", "bae", "a e" (depending on position).
 *
 * The maximum possible length is 3.
 *
 * Constraints:
 * 1. 0 <= s.length() <= 5 * 10^4
 * 2. s consists of English letters, digits, symbols and spaces.
 *
 * Approach: Variable Size Sliding Window
 *
 * 1. Maintain two pointers:
 *    - low:  Starting index of the current window.
 *    - high: Ending index of the current window.
 *
 * 2. Use a HashMap to maintain the frequency of each character
 *    present inside the current window.
 *
 * 3. Expand the window by moving high and adding the incoming
 *    character to the HashMap.
 *
 * 4. If the frequency of the incoming character is 1, it means
 *    the current window contains no duplicate of that character.
 *
 *    Therefore, update the maximum substring length.
 *
 * 5. If the frequency of the incoming character becomes greater
 *    than 1, a duplicate exists in the current window.
 *
 * 6. Shrink the window from the left by moving low:
 *    - Decrease the frequency of the outgoing character.
 *    - If its frequency becomes zero, remove it from the HashMap.
 *    - Continue shrinking until the duplicate is eliminated.
 *
 * 7. Repeat until high reaches the end of the string.
 *
 * Special Algorithm:
 * Variable Size Sliding Window with Two Pointers.
 *
 * Data Structures Used:
 * 1. HashMap<Character, Integer>:
 *    Stores each character as a key and its frequency as a value.
 *
 *    Key   -> Character
 *    Value -> Frequency of that character.
 *
 * 2. Two Pointers:
 *    low and high represent the boundaries of the current window.
 *
 * Underlying Concept:
 * The Sliding Window technique maintains a contiguous portion
 * of the string and dynamically expands or shrinks it.
 *
 * The condition for a valid window is:
 *
 *     Frequency of every character <= 1
 *
 * Whenever a duplicate character appears, shrink the window
 * until the duplicate is removed.
 *
 * This avoids generating and checking every possible substring.
 *
 * Time Complexity: O(N)
 *
 * - The high pointer traverses the string once.
 * - The low pointer also traverses the string at most once.
 * - HashMap insertion, lookup and deletion take O(1) average time.
 *
 * Therefore, the overall time complexity is O(N).
 *
 * Space Complexity: O(min(N, C))
 *
 * - The HashMap stores distinct characters in the current window.
 * - N = Length of the string.
 * - C = Size of the character set.
 *
 * For a fixed character set, auxiliary space is O(1).
 */

import java.util.HashMap;
import java.util.Map;

public class Longest_Substring_Without_Repeating {

    public static void main(String[] args) {

        String s = "abccbaea";

        int n = s.length();

        /*
         * HashMap maintains the frequency of each character
         * present in the current sliding window.
         *
         * Key -> Character
         * Value -> Frequency of that character
         *
         * Example:
         * {a=1, b=1, c=1}
         *
         * This represents a window containing "abc".
         */
        Map<Character, Integer> map = new HashMap<>();

        // low and high represent the boundaries of the sliding window.
        int low = 0, high = 0;

        // Stores the maximum length of a substring without repeating characters.
        int maxLen = 0;

        /*
         * Expand the sliding window by moving the high pointer.
         *
         * Each iteration adds one new character to the current window.
         */
        while (high < n) {

            // Get the incoming character at the high pointer.
            char toAdd = s.charAt(high);

            // Add the character to the HashMap and update its frequency.
            map.put(toAdd, map.getOrDefault(toAdd, 0) + 1);

            /*
             * Check whether the incoming character is appearing
             * for the first time in the current window.
             *
             * If its frequency is 1, there is no duplicate of
             * this character.
             *
             * Therefore, update the maximum valid window length.
             */
            if (map.get(toAdd) == 1) {

                maxLen = Math.max(maxLen, high - low + 1);
            }

            /*
             * If the frequency of the incoming character is greater
             * than 1, a duplicate character exists in the window.
             *
             * Shrink the window from the left until the duplicate
             * character is completely eliminated.
             */
            while (map.get(toAdd) > 1) {

                // Identify the outgoing character at the low pointer.
                char toRemove = s.charAt(low);

                // Decrease the frequency of the outgoing character.
                map.put(toRemove, map.get(toRemove) - 1);

                /*
                 * If the frequency becomes zero, the character
                 * no longer exists in the current window.
                 *
                 * Remove its entry from the HashMap.
                 */
                if (map.get(toRemove) == 0) {
                    map.remove(toRemove);
                }

                // Move the starting boundary of the window forward.
                low++;

            }

            // Expand the window by moving the ending boundary forward.
            high++;

        }

        // Print the maximum length of a substring without duplicates.
        System.out.println(maxLen);

    }

}