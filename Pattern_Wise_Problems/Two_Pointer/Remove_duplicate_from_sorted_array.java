
package Pattern_Wise_Problems.Two_Pointer;

import java.util.Arrays;

public class Remove_duplicate_from_sorted_array {

    public static void main(String[] args) {

        // Problem: Remove duplicate elements from a sorted array.
        // Each unique element should appear only once.
        // The modification must be performed in-place.
        // The relative order of unique elements must be maintained.

        // Constraints:
        // 1. The input array is sorted in non-decreasing order.
        // 2. The array may contain positive, negative, or zero values.
        // 3. No additional array or collection should be used.
        // 4. An empty array or an array with one element must also be handled.

        int[] nums = { 1, 2, 2, 3, 3, 4, 5, 5 };

        int len = nums.length;

        // Edge case: An empty array has no unique elements.
        if (len == 0) {
            System.out.println(Arrays.toString(nums));
            return;
        }

        // Two-pointer technique:
        // i = Slow pointer: Tracks the last unique element.
        // j = Fast pointer: Traverses the array to find new unique elements.

        int i = 0;

        // Start j from 1 because the first element is always unique
        // when the array is non-empty.
        for (int j = 1; j < len; j++) {

            // Compare the current element with the last unique element.
            // If both are equal, the current element is a duplicate.
            // Since the array is sorted, we can simply skip it.
            if (nums[i] != nums[j]) {

                // A different element means we have found a new
                // unique element in the sorted array.

                // Move the slow pointer forward to reserve the next
                // position for the newly discovered unique element.
                i++;

                // Swap only when the unique element is not already
                // present at the correct position.
                // This places the new unique element immediately
                // after the previously stored unique elements.
                if (nums[i] != nums[j]) {

                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;

                }
            }
        }

        // The number of unique elements is i + 1 because
        // array indexing starts from 0.
        int uniqueCount = i + 1;

        // Display the modified array.
        System.out.println("Modified Array: " + Arrays.toString(nums));

        // Display only the unique elements.
        System.out.println("Unique Elements: "
                + Arrays.toString(Arrays.copyOf(nums, uniqueCount)));

        System.out.println("Number of Unique Elements: " + uniqueCount);
    }
}
