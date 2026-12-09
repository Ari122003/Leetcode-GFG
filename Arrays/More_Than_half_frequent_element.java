package Arrays;

/*
 * Problem: Majority Element (More Than n/2 Frequency)
 *
 * Introduction:
 * Given an integer array nums of size n, find the element that appears
 * more than n/2 times in the array.
 *
 * A majority element is an element whose frequency is strictly greater
 * than half of the total array length.
 *
 * Constraints:
 * 1. The array contains n integers.
 * 2. A majority element, if present, appears more than n/2 times.
 * 3. The solution should ideally work in O(n) time and O(1) space.
 *
 * Approach:
 * We use the Boyer-Moore Voting Algorithm to identify a possible
 * majority element.
 *
 * The algorithm maintains two variables:
 * 1. ele   -> Stores the current candidate for the majority element.
 * 2. count -> Tracks the candidate's balance against other elements.
 *
 * Working:
 * 1. Initially, count is 0.
 * 2. If count becomes 0, select the current array element as the new candidate.
 * 3. If the current element matches the candidate, increment count.
 * 4. Otherwise, decrement count.
 * 5. At the end, ele stores the potential majority element.
 *
 * Special Algorithm:
 * Boyer-Moore Voting Algorithm.
 *
 * Underlying Concept:
 * The algorithm works on the cancellation principle.
 * Whenever two different elements are encountered, they cancel each other.
 *
 * Since a majority element appears more than n/2 times, it cannot be
 * completely cancelled by all the other elements.
 *
 * Data Structures Used:
 * No additional data structure is required.
 * Only two variables (ele and count) are used.
 *
 * Time Complexity: O(n)
 * We traverse the array only once.
 *
 * Space Complexity: O(1)
 * We use only two extra variables regardless of the array size.
 *
 * Important Note:
 * Boyer-Moore Voting Algorithm identifies a potential majority element.
 * If the problem does not guarantee that a majority element exists,
 * we must perform a second traversal to verify its actual frequency.
 *
 * Dry Run:
 * nums = [2, 2, 1, 1, 1, 2, 2]
 *
 * Initially: ele = 2, count = 0
 *
 * i = 0 -> nums[i] = 2
 * count == 0, so ele = 2
 * nums[i] == ele -> count = 1
 *
 * i = 1 -> nums[i] = 2
 * nums[i] == ele -> count = 2
 *
 * i = 2 -> nums[i] = 1
 * nums[i] != ele -> count = 1
 *
 * i = 3 -> nums[i] = 1
 * nums[i] != ele -> count = 0
 *
 * i = 4 -> nums[i] = 1
 * count == 0, so ele = 1
 * nums[i] == ele -> count = 1
 *
 * i = 5 -> nums[i] = 2
 * nums[i] != ele -> count = 0
 *
 * i = 6 -> nums[i] = 2
 * count == 0, so ele = 2
 * nums[i] == ele -> count = 1
 *
 * Final Result:
 * ele = 2, count = 1
 *
 * Frequency of 2 = 4
 * n/2 = 7/2 = 3.5
 *
 * Since 4 > 3.5, 2 is the majority element.
 */

public class More_Than_half_frequent_element {

    public static void main(String[] args) {

        int[] nums = new int[] { 2, 2, 1, 1, 1, 2, 2 };

        int ele = nums[0];
        int count = 0;

        // Boyer-Moore Voting Algorithm:
        // Find the potential majority element using the cancellation principle.
        for (int i = 0; i < nums.length; i++) {

            if (count == 0) {
                ele = nums[i];
            }

            if (nums[i] == ele) {
                count++;
            } else {
                count--;
            }

        }

        // Verify whether the candidate actually appears more than n/2 times.
        int freq = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == ele) {
                freq++;
            }
        }

        if (freq > nums.length / 2) {
            System.out.println(ele);
        } else {
            System.out.println("No element repeating more than n/2");
        }

    }

}