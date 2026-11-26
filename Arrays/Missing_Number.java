
package Arrays;

public class Missing_Number {

    public static void main(String[] args) {

        // Problem: Find the missing number from an array
        // containing distinct numbers in the range 0 to n.

        // Example:
        // Input: [3, 1, 2, 6, 0, 5]
        // Output: 4
        // Explanation: The number 4 is missing from the array.

        // Constraints:
        // 1. The array contains n distinct numbers.
        // 2. The numbers belong to the range 0 to n.
        // 3. Exactly one number is missing.
        // 4. The array can be in any order.
        // 5. The array may contain 0 as a valid element.

        int[] nums = { 3, 1, 2, 6, 0, 5 };

        // Step 1: Calculate the actual sum of all elements
        // present in the given array.

        // Initialize sum to 0 because no elements have
        // been added yet.
        int sum = 0;

        // Enhanced for loop traverses each element of the array.
        // Add every element to calculate the actual array sum.
        for (int i : nums) {
            sum += i;
        }

        // Step 2: Determine the value of n.
        // Since the array contains n elements and one number
        // is missing from the range 0 to n, the expected
        // range contains n + 1 numbers.
        int n = nums.length;

        // Step 3: Calculate the expected sum of all numbers
        // from 0 to n using the mathematical formula:
        // TotalSum = n * (n + 1) / 2
        //
        // We use this formula because it calculates the sum
        // without requiring another loop.
        int total = (n * (n + 1)) / 2;

        // Step 4: Find the missing number.
        // Expected sum - Actual sum = Missing number.
        //
        // Since exactly one number is missing and all
        // remaining numbers are distinct, the difference
        // between these sums gives the missing number.
        int missing = total - sum;

        // Step 5: Display the missing number.
        System.out.println(missing);
    }
}
