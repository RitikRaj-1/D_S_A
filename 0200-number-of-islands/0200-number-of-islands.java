class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    dfs(m, n, i, j, grid);
                    count++;
                }
            }
        }
        return count;
    }

    private void dfs(int row, int col, int crow, int ccol, char[][] grid) {
        if(crow < 0 || ccol < 0 || crow >= row || ccol >= col || grid[crow][ccol] == '0') {
            return;
        }
        grid[crow][ccol] = '0';
        dfs(row, col, crow-1, ccol, grid);
        dfs(row, col, crow+1, ccol, grid);
        dfs(row, col, crow, ccol-1, grid);
        dfs(row, col, crow, ccol+1, grid);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna