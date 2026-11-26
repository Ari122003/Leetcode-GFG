package Two_Dimensional_Array;

import java.util.ArrayList;
import java.util.List;

public class Spiral_Traversal {

    public static void main(String[] args) {

        /*
         * PROBLEM:
         * Given a rectangular 2D matrix, visit every element exactly once
         * in clockwise spiral order.
         *
         * Spiral order means:
         * 1. Traverse the top row from left to right.
         * 2. Traverse the right column from top to bottom.
         * 3. Traverse the bottom row from right to left.
         * 4. Traverse the left column from bottom to top.
         * 5. Repeat the same process for the remaining inner matrix.
         *
         * Example:
         * Matrix:
         * 1 2 3 4
         * 5 6 7 8
         * 9 10 11 12
         *
         * Spiral order:
         * 1 -> 2 -> 3 -> 4 -> 8 -> 12 -> 11 -> 10
         * -> 9 -> 5 -> 6 -> 7
         *
         * CONSTRAINTS / ASSUMPTIONS:
         * - Matrix is non-null.
         * - Matrix is non-empty.
         * - Matrix is rectangular, meaning every row has the same number of columns.
         * - The matrix can contain positive, negative, or duplicate values.
         *
         * DATA STRUCTURE:
         * - ArrayList is used to store the final spiral traversal.
         * - ArrayList maintains insertion order, so elements are stored
         * in exactly the order in which they are visited.
         *
         * ALGORITHM:
         * - Boundary-based iterative traversal.
         * - Four variables represent the boundaries of the unvisited
         * portion of the matrix:
         *
         * top -> first unvisited row
         * bottom -> last unvisited row
         * left -> first unvisited column
         * right -> last unvisited column
         *
         * After traversing each side, its boundary is moved inward.
         *
         * TIME COMPLEXITY:
         * O(rows * columns)
         * Every matrix element is visited exactly once.
         *
         * SPACE COMPLEXITY:
         * O(rows * columns)
         * for storing the result in the ArrayList.
         * The boundary variables themselves use only O(1) extra space.
         *
         * ---------------------------------------------------------------
         * DRY RUN:
         *
         * Matrix:
         * 1 2 3 4
         * 5 6 7 8
         * 9 10 11 12
         *
         * Initial boundaries:
         * top = 0, bottom = 2
         * left = 0, right = 3
         *
         * STEP 1: Traverse top row
         * 1 -> 2 -> 3 -> 4
         * top becomes 1
         *
         * STEP 2: Traverse right column
         * 8 -> 12
         * right becomes 2
         *
         * STEP 3: Traverse bottom row from right to left
         * 11 -> 10 -> 9
         * bottom becomes 1
         *
         * STEP 4: Traverse left column from bottom to top
         * 5
         * left becomes 1
         *
         * Remaining matrix:
         * 6 7
         *
         * STEP 5: Traverse top row
         * 6 -> 7
         * top becomes 2
         *
         * At this point top > bottom, so traversal stops.
         *
         * Final result:
         * [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
         *
         * EDGE CASES:
         * 1. Single row:
         * [[1, 2, 3, 4]]
         * Result: [1, 2, 3, 4]
         *
         * 2. Single column:
         * [[1], [2], [3], [4]]
         * Result: [1, 2, 3, 4]
         *
         * 3. Single element:
         * [[5]]
         * Result: [5]
         *
         * 4. Rectangular matrices such as 2x4 or 4x2 are also handled.
         *
         * The if conditions before traversing the bottom row and left column
         * are important because they prevent an already visited row or column
         * from being traversed again.
         */

        int[][] matrix = new int[][] {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 }
        };

        /*
         * Define the four boundaries of the currently unvisited region.
         *
         * Initially, the entire matrix is unvisited:
         *
         * top = first row
         * bottom = last row
         * left = first column
         * right = last column
         */
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        /*
         * ArrayList stores the elements in their spiral visiting order.
         *
         * For example, after traversal:
         * [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
         */
        List<Integer> ans = new ArrayList<>();

        /*
         * Continue processing while there is at least one unvisited
         * row and one unvisited column.
         *
         * top <= bottom -> at least one row remains.
         * left <= right -> at least one column remains.
         */
        while (top <= bottom && left <= right) {

            /*
             * STEP 1: Traverse the TOP ROW.
             *
             * Move from left to right across the current top boundary.
             *
             * Example:
             * 1 -> 2 -> 3 -> 4
             *
             * After visiting this row, it should never be visited again.
             * Therefore, move top one row downward.
             */
            for (int i = left; i <= right; i++) {
                ans.add(matrix[top][i]);
            }

            /*
             * The current top row has been completely processed,
             * so move the top boundary down by one.
             */
            top++;

            /*
             * STEP 2: Traverse the RIGHT COLUMN.
             *
             * Move from the current top boundary down to the bottom boundary.
             *
             * Example:
             * 8
             * 12
             *
             * After visiting the right column, move the right boundary
             * one column to the left because this column is now processed.
             */
            for (int i = top; i <= bottom; i++) {
                ans.add(matrix[i][right]);
            }

            /*
             * The current right column has been completely processed,
             * so move the right boundary one position to the left.
             */
            right--;

            /*
             * STEP 3: Traverse the BOTTOM ROW.
             *
             * Before doing this, check whether a row still exists.
             *
             * This condition is important for matrices such as:
             *
             * 1 2 3
             *
             * After traversing the top row, top becomes greater than bottom.
             * Without this condition, we could try to traverse the same
             * row again and create duplicate elements.
             */
            if (top <= bottom) {

                /*
                 * Traverse the bottom row from right to left.
                 *
                 * Example:
                 * 11 -> 10 -> 9
                 *
                 * We move in reverse because spiral traversal is clockwise.
                 */
                for (int i = right; i >= left; i--) {
                    ans.add(matrix[bottom][i]);
                }

                /*
                 * The bottom row has now been completely processed,
                 * so move the bottom boundary one row upward.
                 */
                bottom--;
            }

            /*
             * STEP 4: Traverse the LEFT COLUMN.
             *
             * Before traversing, check whether a column still exists.
             *
             * This condition prevents duplicate traversal in cases where
             * the remaining unvisited region contains only one column.
             */
            if (left <= right) {

                /*
                 * Traverse the left column from bottom to top.
                 *
                 * Example:
                 * 5
                 *
                 * We move upward because this completes the clockwise
                 * spiral movement around the current layer.
                 */
                for (int i = bottom; i >= top; i--) {
                    ans.add(matrix[i][left]);
                }

                /*
                 * The left column has now been completely processed,
                 * so move the left boundary one column to the right.
                 */
                left++;
            }

            /*
             * At this point, one complete outer layer has been processed.
             *
             * The boundaries have moved inward:
             *
             * top -> down
             * right -> left
             * bottom -> up
             * left -> right
             *
             * The next iteration therefore processes the next inner layer.
             */
        }

        /*
         * Print the elements in clockwise spiral order.
         */
        System.out.println(ans);
    }
}