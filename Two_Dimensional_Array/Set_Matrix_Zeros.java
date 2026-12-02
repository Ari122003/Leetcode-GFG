package Two_Dimensional_Array;

public class Set_Matrix_Zeros {

    /*
     * Problem:
     * Given an m x n matrix, if any element is 0, set its entire row
     * and column to 0.
     *
     * The matrix must be modified in-place without using another matrix.
     *
     * Example:
     * Input: Output:
     * 1 2 3 4 1 0 3 0
     * 5 0 7 8 ---> 0 0 0 0
     * 9 1 2 3 9 0 3 0
     *
     * Constraints:
     * 1. Matrix can have any number of rows and columns.
     * 2. Matrix may contain positive, negative, or zero values.
     * 3. If matrix[i][j] == 0, the complete row i and column j
     * must be converted to zero.
     * 4. The operation should be performed in-place.
     * 5. Extra space should be O(1).
     *
     * Dry Run:
     *
     * Input:
     * 0 1 2 0
     * 3 4 5 2
     * 1 3 1 5
     *
     * Step 1: Find zeroes and use the first row and first column
     * as markers.
     *
     * Zero at (0,0):
     * - First row needs to become zero.
     * - First column needs to become zero.
     * - col0 = 0
     *
     * Zero at (0,3):
     * - First row needs to become zero.
     * - Column 3 needs to become zero.
     * - matrix[0][3] = 0
     *
     * After marking:
     * 0 0 2 0
     * 3 4 5 2
     * 1 3 1 5
     *
     * Step 2: Process the inner matrix using the markers.
     *
     * Row 1 has marker matrix[1][0] = 3, so it is not zero.
     * Column 3 has marker matrix[0][3] = 0, so matrix[1][3] = 0.
     *
     * Row 2 has marker matrix[2][0] = 1, so it is not zero.
     * Column 3 has marker matrix[0][3] = 0, so matrix[2][3] = 0.
     *
     * Step 3: matrix[0][0] == 0, so make the complete first row zero.
     *
     * Step 4: col0 == 0, so make the complete first column zero.
     *
     * Final Output:
     * 0 0 0 0
     * 0 4 5 0
     * 0 3 1 0
     *
     * Approach:
     * Instead of creating separate row[] and col[] arrays, use the
     * first row and first column of the matrix itself as marker storage.
     *
     * For every zero at matrix[row][col]:
     * - matrix[row][0] = 0 marks the complete row.
     * - matrix[0][col] = 0 marks the complete column.
     *
     * The first column requires special handling because matrix[0][0]
     * cannot represent both the first row and first column independently.
     * Therefore, col0 is used to track whether the first column needs
     * to be converted to zero.
     *
     * The matrix is processed in three main stages:
     * 1. Mark rows and columns containing zero.
     * 2. Use the markers to modify the inner matrix.
     * 3. Finally modify the first row and first column.
     *
     * Special Algorithm:
     * This is the O(1) space Set Matrix Zeroes technique using the
     * first row and first column as marker arrays.
     *
     * Data Structures Used:
     * 1. 2D integer array - stores the matrix.
     * 2. Integer variable col0 - tracks the first column.
     * No additional array or data structure is used.
     *
     * Time Complexity:
     * O(rows * cols)
     * The matrix is traversed a constant number of times.
     *
     * Space Complexity:
     * O(1) auxiliary space.
     * Only a few variables are used apart from the input matrix.
     */

    public static void main(String[] args) {

        int[][] matrix = new int[][] {
                { 0, 1, 2, 0 },
                { 3, 4, 5, 2 },
                { 1, 3, 1, 5 }
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        // Tracks whether the first column needs to be converted to zero.
        int col0 = 1;

        /*
         * First Pass:
         * Find every zero and store row/column information in the
         * first column and first row respectively.
         */
        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                if (matrix[row][col] == 0) {

                    if (col == 0) {

                        col0 = 0;

                    } else {

                        matrix[0][col] = 0;
                    }

                    matrix[row][0] = 0;
                }
            }
        }

        /*
         * Second Pass:
         * Use the stored markers to set the inner matrix elements to zero.
         *
         * matrix[row][0] == 0 -> current row must be zero.
         * matrix[0][col] == 0 -> current column must be zero.
         *
         * We start from row 1 and column 1 because the first row and
         * first column are still being used as markers.
         */
        for (int row = 1; row < rows; row++) {

            for (int col = 1; col < cols; col++) {

                if (matrix[row][0] == 0 || matrix[0][col] == 0) {

                    matrix[row][col] = 0;
                }
            }
        }

        /*
         * If matrix[0][0] is zero, the original first row contained
         * a zero, so the complete first row must be zero.
         */
        if (matrix[0][0] == 0) {

            for (int col = 0; col < cols; col++) {

                matrix[0][col] = 0;
            }
        }

        /*
         * If col0 is zero, the original first column contained a zero,
         * so the complete first column must be zero.
         */
        if (col0 == 0) {

            for (int row = 0; row < rows; row++) {

                matrix[row][0] = 0;
            }
        }

        // Print the final matrix.
        for (int[] r : matrix) {

            for (int element : r) {

                System.out.print(element + " ");
            }

            System.out.println();
        }

    }

}