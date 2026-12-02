package Two_Dimensional_Array;

import java.util.Arrays;

public class Rotate_Matrix_90 {

    /*
     * Problem:
     * Given an n x n square matrix, rotate the matrix by 90 degrees clockwise
     * in-place without using another matrix.
     *
     * Example:
     * Input: Output:
     * 1 2 3 7 4 1
     * 4 5 6 ---> 8 5 2
     * 7 8 9 9 6 3
     *
     * Constraints:
     * 1. The matrix must be a square matrix (n x n).
     * 2. The matrix can contain positive, negative, or zero values.
     * 3. The rotation should be performed in-place.
     * 4. No additional n x n matrix should be used.
     *
     * Approach:
     * A 90-degree clockwise rotation can be performed using two steps:
     * 1. Transpose the matrix by swapping elements across the main diagonal.
     * 2. Reverse every row of the transposed matrix.
     *
     * Example:
     * Original Matrix:
     * 1 2 3
     * 4 5 6
     * 7 8 9
     *
     * After Transpose:
     * 1 4 7
     * 2 5 8
     * 3 6 9
     *
     * After Reversing Every Row:
     * 7 4 1
     * 8 5 2
     * 9 6 3
     *
     * Special Algorithm:
     * The solution uses the Transpose + Reverse technique.
     * During transposition, each element matrix[i][j] is swapped with
     * matrix[j][i]. The swap method performs this operation.
     *
     * Data Structures Used:
     * 1. 2D integer array - used to store the matrix.
     * 2. No additional data structure is required because the rotation
     * is performed in-place.
     *
     * Time Complexity:
     * O(n^2) because every element of the n x n matrix is processed.
     *
     * Space Complexity:
     * O(1) auxiliary space because only temporary variables are used
     * for swapping elements. The input matrix itself is not counted.
     */

    // Swaps two elements of the matrix during the transpose operation.
    static void swap(int[][] arr, int i, int j, int row, int col) {

        int temp = arr[row][j];
        arr[row][j] = arr[i][col];
        arr[i][col] = temp;
    }

    // Reverses the elements of a row using the two-pointer technique.
    static void reverse(int[] arr, int start, int end) {

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        // Input square matrix that needs to be rotated by 90 degrees clockwise.
        int[][] matrix = new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

        int n = matrix.length;

        /*
         * row and col start from 0 and move together along the main diagonal.
         * The nested loop swaps elements on opposite sides of the diagonal,
         * effectively transposing the matrix.
         */
        int row = 0;
        int col = 0;

        while (row < n && col < n) {

            int i = row;
            int j = col;

            /*
             * Move diagonally through the matrix and swap corresponding
             * elements to perform the transpose.
             *
             * For example:
             * matrix[0][1] <-> matrix[1][0]
             * matrix[0][2] <-> matrix[2][0]
             * matrix[1][2] <-> matrix[2][1]
             */
            while (i < n && j < n) {

                swap(matrix, i, j, row, col);

                i++;
                j++;
            }

            row++;
            col++;
        }

        /*
         * After transposition, reverse every row.
         * This converts the transposed matrix into a 90-degree
         * clockwise rotated matrix.
         */
        for (int i = 0; i < n; i++) {

            reverse(matrix[i], 0, n - 1);
        }

        // Print the final rotated matrix.
        for (int[] r : matrix) {

            for (int element : r) {

                System.out.print(element + " ");
            }

            System.out.println();
        }

    }

}