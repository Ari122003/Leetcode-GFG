package Pattern_Wise_Problems.Two_Pointer;

/*
 * Problem: Backspace String Compare
 *
 * Introduction:
 * Given two strings 's' and 't', determine whether they are equal
 * after processing all backspace characters ('#').
 *
 * A '#' character represents a backspace, which removes the
 * immediately preceding character if one exists.
 *
 * Example:
 * s = "abe#c"
 * t = "ad#c"
 *
 * After processing backspaces:
 * s = "abc"
 * t = "ac"
 *
 * Therefore, the strings are not equal.
 *
 *
 * Constraints / Assumptions:
 * 1. Strings may contain lowercase English letters and '#'.
 * 2. A backspace removes the immediately preceding valid character.
 * 3. A backspace at the beginning of a string has no effect.
 * 4. Both strings can have different lengths.
 *
 *
 * Approach: Two Pointers (Traversing from Right to Left)
 *
 * Instead of constructing new strings after processing backspaces,
 * traverse both strings from right to left.
 *
 * 1. Initialize two pointers:
 *      i = s.length() - 1
 *      j = t.length() - 1
 *
 * 2. Use two separate skip counters:
 *      skip1 for string s
 *      skip2 for string t
 *
 * 3. For each string, traverse backwards:
 *      - If '#' is encountered, increment the skip counter.
 *      - If a normal character is encountered and the skip counter
 *        is greater than zero, decrement the counter and skip
 *        that character.
 *      - Otherwise, stop because a valid character is found.
 *
 * 4. Compare the remaining valid characters:
 *      - If both pointers are out of bounds, both strings are equal.
 *      - If only one pointer is out of bounds, strings are different.
 *      - If the characters are different, strings are different.
 *
 * 5. If the characters match, move both pointers backwards and
 *    continue comparing.
 *
 *
 * Special Algorithm:
 * Two Pointer Technique with Backward Traversal.
 *
 *
 * Data Structures Used:
 * 1. String: Stores the input strings.
 * 2. Integer Pointers: Track the current positions in both strings.
 * 3. Integer Skip Counters: Track the number of characters to skip
 *    because of backspace operations.
 *
 * No additional data structure is required.
 *
 *
 * Underlying Concept:
 * Lazy Backspace Processing
 *
 * Instead of modifying the strings or creating new strings,
 * backspaces are processed dynamically while traversing backwards.
 *
 * Traversing backwards is useful because a backspace affects
 * the character immediately before it.
 *
 * By counting backspaces first, we can determine which characters
 * should be ignored without actually modifying the strings.
 *
 *
 * Time Complexity:
 * O(n + m)
 *
 * Each character in both strings is visited at most once.
 *
 * Space Complexity:
 * O(1)
 *
 * Only pointers and skip counters are used.
 * No additional strings or data structures are created.
 */

public class Backspace_String_Compare {

    public static void main(String[] args) {

        String s = "abe#c";
        String t = "ad#c";

        // Step 1: Initialize pointers at the last characters
        // of both strings to process backspaces from right to left.
        int i = s.length() - 1, j = t.length() - 1;

        // Step 2: Continue until both strings have been completely processed.
        while (i >= 0 || j >= 0) {

            // Step 3: Process backspaces in the first string.
            int skip1 = 0;

            while (i >= 0) {

                if (s.charAt(i) == '#') {

                    // Encountering '#' means one preceding character
                    // must be skipped.
                    skip1++;
                    i--;

                } else if (skip1 > 0) {

                    // Skip the current character because it is
                    // affected by a previously encountered backspace.
                    skip1--;
                    i--;

                } else {

                    // Found a valid character that is not affected
                    // by any pending backspace.
                    break;
                }
            }

            // Step 4: Process backspaces in the second string.
            int skip2 = 0;

            while (j >= 0) {

                if (t.charAt(j) == '#') {

                    // Increment the counter to skip one preceding character.
                    skip2++;
                    j--;

                } else if (skip2 > 0) {

                    // Skip the character affected by a backspace.
                    skip2--;
                    j--;

                } else {

                    // Found a valid character for comparison.
                    break;
                }
            }

            /*
             * Step 5: Check whether either string has been exhausted.
             *
             * If one pointer is out of bounds while the other is not,
             * the processed strings have different lengths.
             *
             * If both pointers are out of bounds, both strings
             * have been processed completely and are equal.
             */
            if (i < 0 || j < 0) {

                if (i != j) {
                    System.out.println("Not same");
                    return;
                }

                break;
            }

            /*
             * Step 6: Compare the valid characters.
             *
             * If the characters differ, the processed strings
             * cannot be equal.
             */
            if (s.charAt(i) != t.charAt(j)) {
                System.out.println("Not same");
                return;
            }

            // Step 7: Move both pointers backwards to compare
            // the next valid characters.
            i--;
            j--;
        }

        System.out.println("same");

    }

}