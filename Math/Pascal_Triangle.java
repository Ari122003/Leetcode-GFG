package Math;

import java.util.ArrayList;

public class Pascal_Triangle {

    public static void main(String[] args) {

        /*
         * PROBLEM:
         * Given an integer numRows, generate the first numRows of
         * Pascal's Triangle.
         *
         * Pascal's Triangle is a triangular arrangement of numbers where:
         *
         * 1
         * 1 1
         * 1 2 1
         * 1 3 3 1
         * 1 4 6 4 1
         *
         * The first and last element of every row are always 1.
         *
         * Every inner element is calculated as:
         *
         * current element =
         * element directly above-left + element directly above-right
         *
         * For example:
         *
         * 1 3 3 1
         * \ / \ / \ /
         * 4 6 4
         *
         * Therefore:
         * 4 = 1 + 3
         * 6 = 3 + 3
         * 4 = 3 + 1
         *
         * CONSTRAINTS / ASSUMPTIONS:
         * - numRows represents the number of rows required.
         * - numRows should be non-negative.
         * - If numRows = 0, the result should be an empty list.
         * - The result contains exactly numRows rows.
         *
         * DATA STRUCTURE:
         * - ArrayList<ArrayList<Integer>> is used to store the complete
         * Pascal's Triangle.
         * - The outer ArrayList stores all rows.
         * - Each inner ArrayList represents one row.
         *
         * ALGORITHM:
         * - Build Pascal's Triangle row by row.
         * - For every row, create a new ArrayList.
         * - The first and last elements are always 1.
         * - For every element between them, use the two values from
         * the previous row:
         *
         * ans.get(i - 1).get(j - 1)
         * +
         * ans.get(i - 1).get(j)
         *
         * - After completing a row, add it to the outer ArrayList.
         *
         * TIME COMPLEXITY:
         * O(numRows^2)
         *
         * The number of elements in the triangle is:
         * 1 + 2 + 3 + ... + numRows = O(numRows^2)
         *
         * SPACE COMPLEXITY:
         * O(numRows^2)
         *
         * This is required to store the complete Pascal's Triangle.
         *
         * ---------------------------------------------------------------
         * DRY RUN:
         *
         * numRows = 5
         *
         * i = 0:
         * j = 0 -> first element -> 1
         * row = [1]
         * ans = [[1]]
         *
         * i = 1:
         * j = 0 -> first element -> 1
         * j = 1 -> last element -> 1
         * row = [1, 1]
         * ans = [[1], [1, 1]]
         *
         * i = 2:
         * j = 0 -> 1
         * j = 1 -> ans[1][0] + ans[1][1]
         * -> 1 + 1 = 2
         * j = 2 -> 1
         * row = [1, 2, 1]
         *
         * i = 3:
         * j = 0 -> 1
         * j = 1 -> 1 + 2 = 3
         * j = 2 -> 2 + 1 = 3
         * j = 3 -> 1
         * row = [1, 3, 3, 1]
         *
         * i = 4:
         * j = 0 -> 1
         * j = 1 -> 1 + 3 = 4
         * j = 2 -> 3 + 3 = 6
         * j = 3 -> 3 + 1 = 4
         * j = 4 -> 1
         * row = [1, 4, 6, 4, 1]
         *
         * FINAL RESULT:
         * [[1], [1, 1], [1, 2, 1],
         * [1, 3, 3, 1], [1, 4, 6, 4, 1]]
         *
         * EDGE CASES:
         *
         * 1. numRows = 0
         * No rows are required.
         * Result = []
         *
         * 2. numRows = 1
         * Result = [[1]]
         *
         * 3. numRows = 2
         * Result = [[1], [1, 1]]
         *
         * The condition (j == 0 || j == i) handles the first and
         * last elements of every row and prevents accessing invalid
         * indexes in the previous row.
         */

        int numRows = 5;

        /*
         * The outer ArrayList stores all rows of Pascal's Triangle.
         *
         * Example:
         * ans = [
         * [1],
         * [1, 1],
         * [1, 2, 1]
         * ]
         */
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        /*
         * Build the triangle one row at a time.
         *
         * i represents the current row index.
         *
         * Since indexing starts from 0:
         * i = 0 -> first row
         * i = 1 -> second row
         * i = 2 -> third row
         *
         * Therefore, i continues until numRows - 1.
         */
        for (int i = 0; i <= numRows - 1; i++) {

            /*
             * Create a new ArrayList for the current row.
             *
             * Every row has exactly i + 1 elements.
             *
             * For example:
             * i = 0 -> 1 element
             * i = 1 -> 2 elements
             * i = 2 -> 3 elements
             */
            ArrayList<Integer> row = new ArrayList<>();

            /*
             * Traverse every position of the current row.
             *
             * j represents the position inside the current row.
             *
             * Since row i contains i + 1 elements,
             * valid indexes are 0 through i.
             */
            for (int j = 0; j <= i; j++) {

                /*
                 * The first and last elements of every Pascal row
                 * are always 1.
                 *
                 * j == 0 -> first element
                 * j == i -> last element
                 *
                 * Example:
                 * [1, 4, 6, 4, 1]
                 * ^ ^
                 * first last
                 *
                 * We use continue after adding 1 because there is no
                 * need to calculate these boundary elements using
                 * the previous row.
                 */
                if (j == 0 || j == i) {
                    row.add(1);
                    continue;
                }

                /*
                 * Calculate an INNER element of the current row.
                 *
                 * Every inner element is the sum of the two elements
                 * directly above it in the previous row:
                 *
                 * 1 3 3 1
                 * \ / \ / \ /
                 * 4 6 4
                 *
                 * For j = 2:
                 *
                 * previous row[j - 1] = 3
                 * previous row[j] = 3
                 *
                 * current element = 3 + 3 = 6
                 *
                 * ans.get(i - 1) -> previous row
                 * get(j - 1) -> upper-left element
                 * get(j) -> upper-right element
                 */
                int ele = ans.get(i - 1).get(j - 1)
                        + ans.get(i - 1).get(j);

                /*
                 * Add the calculated inner element to the current row.
                 */
                row.add(ele);
            }

            /*
             * The current row is now complete.
             *
             * Add it to ans so that:
             * 1. It becomes part of the final result.
             * 2. It can be used as the previous row when calculating
             * the next row.
             */
            ans.add(row);
        }

        /*
         * Print the complete Pascal's Triangle.
         */
        System.out.println(ans);
    }
}