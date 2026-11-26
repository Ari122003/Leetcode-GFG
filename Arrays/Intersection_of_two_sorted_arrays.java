package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Intersection_of_two_sorted_arrays {

    public static void main(String[] args) {
        /*
         * Problem:
         * Given two arrays sorted in non-decreasing order, find their intersection.
         * An element is included once for every occurrence that appears in both
         * arrays. Therefore, duplicate values are preserved up to the number of
         * times they occur in both arrays (for example, two 3s in both arrays
         * produce two 3s in the answer).
         *
         * Constraints/assumptions:
         * - Both input arrays are already sorted in non-decreasing order.
         * - Either array may be empty.
         * - The arrays may contain duplicate values and negative values.
         * - The input arrays are not modified by this solution.
         *
         * Algorithm and data structures:
         * This is a two-pointer algorithm. Pointer i scans nums1 and pointer j
         * scans nums2. Because both arrays are sorted, comparing nums1[i] and
         * nums2[j] tells us which pointer can safely move:
         *   1. If nums1[i] is smaller, it cannot match the current or any later
         *      value in nums2, so move i.
         *   2. If nums2[j] is smaller, it cannot match the current or any later
         *      value in nums1, so move j.
         *   3. If they are equal, the value belongs in the intersection. Add it
         *      and move both pointers so that each occurrence is used once.
         *
         * ArrayList is used to collect the result because the result size is not
         * known before the scan. It is converted to an int[] after the scan.
         *
         * Complexity:
         * - Time: O(m + n), where m and n are the input array lengths. Each
         *   pointer moves only forward and never visits an element twice.
         * - Extra space: O(k) for the returned result, where k is its length;
         *   apart from the result container, the two-pointer scan uses O(1)
         *   additional space.
         *
         * Edge cases:
         * - If either array is empty, the while loop is skipped and the result
         *   is an empty array.
         * - If there is no common value, the result is also empty.
         * - Duplicate values are handled correctly because both pointers move
         *   together only when a match is found.
         */
        int[] nums1 = { 1, 2, 2, 3, 3, 3 }, nums2 = { 2, 3, 3, 4, 5, 7 };

        /*
         * Dry run for the above example:
         *
         * Step | i, j | nums1[i], nums2[j] | Decision                         | arr
         * -----+------+--------------------+----------------------------------+-----------
         *  1   | 0, 0 |        1, 2        | 1 < 2, move i                   | []
         *  2   | 1, 0 |        2, 2        | Match; add 2, move i and j      | [2]
         *  3   | 2, 1 |        2, 3        | 2 < 3, move i                   | [2]
         *  4   | 3, 1 |        3, 3        | Match; add 3, move i and j      | [2, 3]
         *  5   | 4, 2 |        3, 3        | Match; add 3, move i and j      | [2, 3, 3]
         *  6   | 5, 3 |        3, 4        | 3 < 4, move i                   | [2, 3, 3]
         *
         * Now i == 6, which is the length of nums1, so the loop stops.
         * The remaining values in nums2 cannot have a match because nums1 has
         * no elements left to inspect. The final output is [2, 3, 3].
         */
        int i = 0, j = 0;

        int m = nums1.length;
        int n = nums2.length;

        List<Integer> arr = new ArrayList<>();

        while (i < m && j < n) {

            if (nums1[i] < nums2[j]) {
                // nums1[i] is too small to match nums2[j] or any later value.
                i++;
            } else if (nums1[i] > nums2[j]) {
                // nums2[j] is too small to match nums1[i] or any later value.
                j++;
            } else {
                // Equal values form one matching occurrence in the intersection.
                arr.add(nums1[i]);

                // Move both pointers so this occurrence is not counted again.
                i++;
                j++;
            }

        }

        // Convert the dynamically collected intersection to the required array form.
        int[] ans = arr.stream().mapToInt(Integer::intValue).toArray();

        System.out.println(Arrays.toString(ans));
    }

}
