package Pattern_Wise_Problems.Two_Pointer;

import java.util.Arrays;

public class Move_Zeros_to_end {
    public static void main(String[] args) {

        int[] nums = { 1, 0, 2, 0, 3, 0, 0, 4, 0, 0, 5 };

        // Problem: Given an integer array nums, move all occurrences of 0 to the end of
        // the array while maintaining the relative order of all non-zero elements.

        // The operation must be performed in-place, meaning we should modify the
        // original array instead of creating another array.

        // Initialize pointer i to locate the first zero in the array.
        int i = 0;

        // Store the length of the array to avoid repeatedly accessing it.
        int len = nums.length;

        // STEP 1: Find the first zero in the array.
        // Move i forward as long as the current element is non-zero.
        // Once this loop stops, either i points to the first zero
        // or i reaches len, meaning no zero exists.
        while (i < len && nums[i] != 0) {
            i++;
        }

        // STEP 2: Move non-zero elements into the zero positions.
        // Continue until i reaches the end of the array.
        while (i < len) {

            // Initialize j at the position immediately after i.
            // This ensures we search only the elements after the zero.
            int j = i + 1;

            // STEP 3: Find the next non-zero element.
            // Skip all consecutive zeroes until a non-zero element
            // is found or the end of the array is reached.
            while (j < len && nums[j] == 0) {
                j++;
            }

            // STEP 4: Check whether a non-zero element was found.
            // If j reaches len, no non-zero elements remain.
            // Therefore, all remaining elements are already zeroes.
            // No further swapping is required, so terminate the method.
            if (j == len) {
                return;
            }

            // STEP 5: Swap nums[i] and nums[j].
            // nums[i] contains zero and nums[j] contains a non-zero value.
            // This moves the non-zero element to the zero position
            // and shifts the zero towards the end.
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;

            // Move i forward to continue searching for the next zero.
            // The next iteration will find the next non-zero element
            // after this position and swap it into place if necessary.
            i++;
        }

        System.out.println(Arrays.toString(nums));
    }

}
