class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;       // Number of rows in the matrix.
        int n = matrix[0].length;    // Number of columns in the matrix.

        // Start at the top-right corner of the matrix.
        // This position allows us to eliminate an entire row or column
        // based on how the current element compares with the target.
        int row = 0;
        int col = n - 1;

        // Continue searching while the current position is within
        // the boundaries of the matrix.
        while (row < m && col >= 0) {

            // If the current element matches the target, we found it.
            if (matrix[row][col] == target) {
                return true;
            }

            // If the current element is smaller than the target,
            // every element in this column at or below the current
            // position is not necessarily smaller, but all elements
            // to the left in this row are smaller or equal.
            // Therefore, eliminate this row and move down.
            else if (matrix[row][col] < target) {
                row++;
            }

            // If the current element is greater than the target,
            // every element below it in this column is also greater.
            // Therefore, eliminate this column and move left.
            else {
                col--;
            }
        }

        // The search boundaries crossed, so the target does not exist
        // in the matrix.
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna