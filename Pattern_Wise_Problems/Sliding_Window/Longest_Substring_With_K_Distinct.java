import java.util.HashMap;
import java.util.Map;

/*
 * Problem: Longest Substring with K Distinct Characters
 *
 * Introduction:
 * Given a string s and an integer k, find the length of the longest
 * contiguous substring containing exactly k distinct characters.
 *
 * Example:
 * Input:
 * s = "aabacbebebe"
 * k = 3
 *
 * Output: 7
 *
 * Explanation:
 * The longest valid substring is "cbebebe".
 *
 * Distinct characters: {c, b, e}
 * Substring length = 7
 *
 * Constraints:
 * 1. 1 <= s.length <= 10^5
 * 2. 1 <= k <= s.length
 * 3. The substring must be contiguous.
 *
 * Approach: Variable-Size Sliding Window + HashMap
 *
 * 1. Initialize two pointers:
 *    - low = 0
 *    - high = 0
 *
 * 2. Use a HashMap to maintain the frequency of characters
 *    present in the current window.
 *
 * 3. Expand the window:
 *    - Add s.charAt(high) to the HashMap.
 *    - Increase its frequency.
 *
 * 4. Check whether the window contains exactly K distinct characters:
 *    - If map.size() == k, calculate the window length.
 *    - Update maxLen if the current window is longer.
 *
 * 5. If the number of distinct characters exceeds K:
 *    - Remove the leftmost character from the window.
 *    - Decrease its frequency in the HashMap.
 *    - If its frequency becomes zero, remove it from the HashMap.
 *    - Move low forward until the window contains at most K distinct
 *      characters.
 *
 * 6. Move high forward and repeat until the entire string is traversed.
 *
 * Special Algorithm:
 * Variable-Size Sliding Window + HashMap Frequency Counting.
 *
 * Underlying Concept:
 * The HashMap maintains the frequency of every character in the
 * current sliding window.
 *
 * Important observations:
 *
 * - map.size() represents the number of distinct characters.
 * - map.get(character) represents the frequency of that character.
 * - A character should be removed from the map only when its
 *   frequency becomes zero.
 *
 * Window conditions:
 * - map.size() <= k : Valid window for maintaining at most K distinct.
 * - map.size() > k  : Invalid window; shrink it.
 * - map.size() == k : Update the maximum length.
 *
 * Data Structures Used:
 * 1. String: Stores the input characters.
 * 2. HashMap<Character, Integer>:
 *    Stores each character and its frequency in the current window.
 * 3. Variables:
 *    - low: Left boundary of the window.
 *    - high: Right boundary of the window.
 *    - maxLen: Maximum valid substring length.
 *
 * Time Complexity: O(N)
 * - The high pointer traverses the string at most N times.
 * - The low pointer also traverses the string at most N times.
 * - HashMap insertion, lookup and deletion take O(1) average time.
 * - Overall: O(N).
 *
 * Space Complexity: O(K)
 * - The HashMap stores at most K distinct characters after shrinking.
 * - For a fixed character set, this is bounded by O(1).
 */

public class Longest_Substring_With_K_Distinct {

    public static void main(String[] args) {

        String s = "aabacbebebe";
        int k = 3;

        int len = s.length();

        Map<Character, Integer> map = new HashMap<>();

        int low = 0, high = 0;

        int maxLen = -1;

        // Step 1: Expand the window and maintain character frequencies.
        while (high < len) {

            char toAdd = s.charAt(high);

            // Add the incoming character or increase its existing frequency.
            map.put(toAdd, map.getOrDefault(toAdd, 0) + 1);

            // Step 2: Update maximum length when exactly K distinct
            // characters are present in the current window.
            if (map.size() == k) {
                maxLen = Math.max(maxLen, high - low + 1);
            }

            // Step 3: Shrink the window if distinct characters exceed K.
            while (map.size() > k) {

                char toRemove = s.charAt(low);

                // Decrease the frequency of the outgoing character.
                map.put(toRemove, map.get(toRemove) - 1);

                // Remove the character completely when its frequency is zero.
                if (map.get(toRemove) == 0) {
                    map.remove(toRemove);
                }

                low++;
            }

            // Step 4: Move the right pointer to expand the window.
            high++;

        }

        System.out.println(maxLen);
    }

}