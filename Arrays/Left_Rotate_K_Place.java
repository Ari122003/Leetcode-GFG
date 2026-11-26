
package Arrays;

public class Left_Rotate_K_Place {

    // Problem: Left rotate an array by K positions.
    // Approach: Reversal Algorithm.
    // Data Structure: Integer Array.
    // Algorithm: In-place array reversal using two pointers.
    // Time Complexity: O(N).
    // Auxiliary Space Complexity: O(1).

    // This helper method reverses a portion of the array
    // between the given start and end indices.
    static void reverse(int[] arr, int start, int end) {

        // Two-pointer approach:
        // Start points to the first element.
        // End points to the last element.
        // Continue until both pointers meet or cross each other.
        while (start < end) {

            // Swap the elements at start and end indices.
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            // Move start towards the right.
            start++;

            // Move end towards the left.
            end--;
        }
    }

    public static void main(String[] args) {

        // Given array and number of positions to rotate.
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        int k = 3;

        // Find the total number of elements.
        int len = arr.length;

        // Edge case: An empty array cannot be rotated.
        // Also, avoid division by zero.
        if (len == 0) {
            return;
        }

        // Normalize K to handle rotations greater than array length.
        // Example: 10 % 7 = 3.
        // Rotating by 10 positions is equivalent to rotating by 3.
        int rotate = k % len;

        // If rotate is 0, the array is already in the required order.
        if (rotate == 0) {
            for (int i : arr) {
                System.out.print(i + " ");
            }
            return;
        }

        // STEP 1:
        // Reverse the entire array.
        // Original: [1, 2, 3, 4, 5, 6, 7]
        // Result: [7, 6, 5, 4, 3, 2, 1]
        reverse(arr, 0, len - 1);

        // STEP 2:
        // Reverse the first (N-K) elements.
        // Here, N-K = 7-3 = 4.
        // Result: [4, 5, 6, 7, 3, 2, 1]
        reverse(arr, 0, len - 1 - rotate);

        // STEP 3:
        // Reverse the remaining K elements.
        // Here, K = 3.
        // Result: [4, 5, 6, 7, 1, 2, 3]
        reverse(arr, len - rotate, len - 1);

        // Print the final rotated array.
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
