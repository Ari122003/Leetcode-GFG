package Pattern_Wise_Problems.Two_Pointer;

import java.util.Arrays;

public class Rearrange_array_alternate_sign {
    /*
     * Problem: rearrange an array so positive and negative values appear
     * alternately, beginning with a positive value, while preserving the
     * original relative order of the positive values and of the negative
     * values.
     *
     * Input requirements: the array must contain an equal number of strictly
     * positive and strictly negative values (so its length is even), and it
     * must not contain zero. These requirements ensure every destination
     * index exists and every output slot receives a value.
     *
     * Approach: scan the input once and write each value directly into its
     * next sign-specific output position. This uses an auxiliary array of
     * length n, takes O(n) time, and preserves each sign's input order.
     */
    public static void main(String[] args) {
        int[] nums = new int[] { 3, 1, -2, -5, 2, -4 };

        int n = nums.length;

        // A separate array is needed because values are moved into
        // sign-specific positions in the required alternating order.
        int[] ans = new int[n];

        // The first positive goes at index 0, the first negative at index 1;
        // advancing by two keeps all positive and negative slots separate.
        int pos = 0, neg = 1;

        // Scanning left to right and filling each sign's slots left to right
        // preserves the original relative order within each sign.
        for (int i = 0; i < n; i++) {

            if (nums[i] > 0) {
                ans[pos] = nums[i];

                pos += 2;
            } else {
                // The input contract excludes zero; otherwise zero would be
                // classified as a negative value by this condition.
                ans[neg] = nums[i];
                neg += 2;
            }
        }

        // An empty input is safe and produces an empty result. Inputs with
        // unequal positive/negative counts violate the contract and may
        // leave slots unfilled or run past the output array.
        System.out.println(Arrays.toString(ans));
    }

}
