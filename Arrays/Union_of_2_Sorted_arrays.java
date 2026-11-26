package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Problem:
 * Given two sorted integer arrays, combine their values into one sorted
 * result. When the same value occurs at the current position in both arrays,
 * it is added only once.
 *
 * Assumptions and constraints:
 * 1. nums1 and nums2 are sorted in non-decreasing order.
 * 2. The arrays may have different lengths, including length zero.
 * 3. Values may be negative or positive.
 * 4. This implementation removes duplicates shared by the two arrays.
 *    It does not remove repeated values that already occur within one input
 *    array. If a strictly unique mathematical union is required, duplicate
 *    values within each input must also be skipped.
 *
 * Algorithm and data structures:
 * - The algorithm is a two-pointer merge, similar to the merge step of merge
 *   sort.
 * - i points to the next unprocessed value in nums1, and j points to the next
 *   unprocessed value in nums2.
 * - An ArrayList stores the result because its size is not known in advance.
 * - Finally, the list is converted to an int[] for convenient array output.
 *
 * Complexity:
 * - Time: O(m + n), because each input element is examined at most once.
 * - Auxiliary space: O(m + n) for the result list and output array.
 */
public class Union_of_2_Sorted_arrays {

    public static void main(String[] args) {

        int[] nums1 = { 1, 2, 3, 4, 4, 5 }, nums2 = { 1, 2, 7 };

        int m = nums1.length, n = nums2.length;

        // ArrayList is used because the final result length depends on the
        // overlap between the two input arrays.
        List<Integer> arr = new ArrayList<>();

        // Each pointer marks the first element that has not been processed.
        int i = 0, j = 0;

        // Process both arrays while both pointers are within their bounds.
        while (i < m && j < n) {
            if (nums1[i] < nums2[j]) {
                // The smaller value cannot be produced by the other array's
                // current or future values, so add it and advance i.
                arr.add(nums1[i]);
                i++;
            } else if (nums1[i] > nums2[j]) {
                // For the same reason, add nums2[j] and advance j.
                arr.add(nums2[j]);
                j++;
            } else {
                // Equal values represent one shared value. Add it once and
                // advance both pointers so it is not added twice.
                arr.add(nums1[i]);
                i++;
                j++;
            }

        }

        // If nums2 is exhausted first, every remaining nums1 value is already
        // in sorted order, so append the remaining suffix directly.
        while (i < m) {
            arr.add(nums1[i++]);
        }

        // If nums1 is exhausted first, append the remaining nums2 suffix.
        while (j < n) {
            arr.add(nums2[j++]);
        }

        // Convert the dynamically sized list to a primitive int array.
        int[] ans = arr.stream().mapToInt(Integer::intValue).toArray();

        System.out.println(Arrays.toString(ans));

    }

}
