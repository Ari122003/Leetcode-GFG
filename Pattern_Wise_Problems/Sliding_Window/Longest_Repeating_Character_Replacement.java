/*
 * Problem: Longest Repeating Character Replacement
 *
 * Introduction:
 * Given a string s and an integer k, you can replace at most k
 * characters in the string with any other uppercase English character.
 *
 * Your task is to find the length of the longest substring that
 * can be converted into a substring containing only the same character
 * by performing at most k replacements.
 *
 * Example:
 * Input:  s = "AABABBA", k = 1
 * Output: 4
 *
 * Explanation:
 * The substring "AABA" can be converted into "AAAA"
 * by replacing one 'B' with 'A'.
 *
 * Therefore, the maximum valid substring length is 4.
 *
 * Constraints:
 * 1. 1 <= s.length() <= 10^5
 * 2. 0 <= k <= s.length()
 * 3. s consists of uppercase English letters (A-Z).
 *
 * Approach: Variable Size Sliding Window
 *
 * 1. Maintain two pointers:
 *    - low:  Starting index of the current window.
 *    - high: Ending index of the current window.
 *
 * 2. Use a HashMap to maintain the frequency of each character
 *    inside the current sliding window.
 *
 * 3. Maintain maxWindowFreq, which stores the maximum frequency
 *    of a single character encountered in the current window.
 *
 * 4. Expand the window by moving high and adding the incoming
 *    character to the HashMap.
 *
 * 5. Calculate the number of replacements required:
 *
 *       replacements = windowLength - maxWindowFreq
 *
 *    Explanation:
 *    - Keep the character having the highest frequency.
 *    - Replace all other characters with that character.
 *
 * 6. If replacements <= k, the current window is valid.
 *    Update the maximum window length.
 *
 * 7. If replacements > k, shrink the window from the left
 *    until the replacement condition becomes valid again.
 *
 * 8. Continue until high reaches the end of the string.
 *
 * Special Algorithm:
 * Variable Size Sliding Window with Two Pointers.
 *
 * Data Structures Used:
 *
 * 1. HashMap<Character, Integer>:
 *    Maintains the frequency of each character in the window.
 *
 *    Key   -> Character
 *    Value -> Frequency of that character.
 *
 * 2. Two Pointers:
 *    low and high define the boundaries of the current window.
 *
 * Underlying Concept:
 *
 * The main observation is that we do not need to try every possible
 * character replacement.
 *
 * Instead, we identify the most frequent character in the window
 * and treat it as the character we want the entire window to contain.
 *
 * Number of replacements required:
 *
 *       Window Length - Maximum Character Frequency
 *
 * Example:
 * Window = "AABAB"
 *
 * Frequencies:
 * A = 3
 * B = 2
 *
 * maxWindowFreq = 3
 * windowLength = 5
 *
 * replacements = 5 - 3 = 2
 *
 * We need 2 replacements to convert "AABAB" into "AAAAA".
 *
 * Important Observation:
 * maxWindowFreq is not decreased when the window shrinks.
 *
 * It stores the highest frequency encountered during the sliding
 * window process, rather than recalculating the exact maximum
 * frequency after every removal.
 *
 * This optimization is safe for finding the maximum window length.
 *
 * Time Complexity: O(N)
 *
 * - The high pointer traverses the string once.
 * - The low pointer traverses the string at most once.
 * - HashMap operations take O(1) average time.
 *
 * Therefore, overall time complexity is O(N).
 *
 * Space Complexity: O(C)
 *
 * - The HashMap stores character frequencies.
 * - C represents the size of the character set.
 *
 * For uppercase English letters, C = 26.
 * Therefore, auxiliary space complexity is O(1).
 */

import java.util.HashMap;
import java.util.Map;

public class Longest_Repeating_Character_Replacement {

    public static void main(String[] args) {

        String s = "AABABBA";

        // Maximum number of character replacements allowed.
        int k = 1;

        int n = s.length();

        /*
         * HashMap maintains the frequency of each character
         * present inside the current sliding window.
         *
         * Key -> Character
         * Value -> Frequency of that character.
         */
        Map<Character, Integer> map = new HashMap<>();

        // low and high represent the boundaries of the sliding window.
        int low = 0, high = 0;

        /*
         * Stores the highest frequency of a single character
         * encountered in the current window during expansion.
         *
         * This value helps determine the minimum number of
         * replacements required to make the window uniform.
         */
        int maxWindowFreq = 0;

        // Stores the maximum valid window length found so far.
        int maxLen = 0;

        /*
         * Expand the sliding window by moving the high pointer.
         *
         * Each iteration adds one new character to the current window.
         */
        while (high < n) {

            // Get the incoming character at the high pointer.
            char toAdd = s.charAt(high);

            // Add the character and update its frequency in the HashMap.
            map.put(toAdd, map.getOrDefault(toAdd, 0) + 1);

            /*
             * Get the updated frequency of the incoming character.
             */
            int currFreq = map.get(toAdd);

            /*
             * Update the maximum character frequency encountered.
             *
             * We only increase this value when a character's
             * frequency becomes greater than the previous maximum.
             */
            maxWindowFreq = Math.max(maxWindowFreq, currFreq);

            // Calculate the current window length.
            int windowLength = high - low + 1;

            /*
             * Calculate the number of replacements required
             * to make every character in the window identical.
             *
             * Keep the most frequent character unchanged and
             * replace all remaining characters.
             */
            int replacement = windowLength - maxWindowFreq;

            /*
             * Check whether the current window is valid.
             *
             * If the number of required replacements is <= k,
             * the window can be converted into a uniform substring.
             *
             * Update the maximum valid window length.
             */
            if (replacement <= k) {
                maxLen = Math.max(maxLen, windowLength);
            }

            /*
             * Shrink the window whenever more than k replacements
             * are required.
             *
             * Remove characters from the left until the window
             * satisfies the replacement constraint again.
             *
             * Note:
             * maxWindowFreq is intentionally NOT recalculated here.
             * It maintains the historical maximum frequency.
             */
            while ((high - low + 1) - maxWindowFreq > k) {

                // Identify the outgoing character.
                char toRemove = s.charAt(low);

                // Decrease the frequency of the outgoing character.
                map.put(toRemove, map.get(toRemove) - 1);

                /*
                 * If the character frequency becomes zero,
                 * remove its entry from the HashMap.
                 */
                if (map.get(toRemove) == 0) {
                    map.remove(toRemove);
                }

                // Move the starting boundary forward.
                low++;
            }

            // Expand the window by moving the ending boundary forward.
            high++;
        }

        // Print the maximum substring length.
        System.out.println(maxLen);

    }
}