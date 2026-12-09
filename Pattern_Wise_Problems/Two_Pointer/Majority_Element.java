package Pattern_Wise_Problems.Two_Pointer;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class Majority_Element {
    public static void main(String[] args) {

        int[] nums = new int[] { 2, 2, 1, 1, 1, 2, 2 };

        Arrays.sort(nums);

        int i = 0;

        int maxFreq = 0;
        int majEle = nums[0];

        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != nums[i]) {

                int freq = j - i;

                if (freq > maxFreq) {
                    maxFreq = freq;
                    majEle = nums[i];
                }

                i = j;
            }
        }

        if (nums.length - i > maxFreq) {
            majEle = nums[i];
        }

        System.out.println(majEle);
    }

}
