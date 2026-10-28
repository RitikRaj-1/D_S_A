class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        //for first and last columns
        for(int i=0; i<m; i++) {
            dfs(i, 0, m, n, grid);
            dfs(i, n-1, m, n, grid);
        }

        //for first and last rows
        for(int i=0; i<n; i++) {
            dfs(0, i, m, n, grid);
            dfs(m-1, i, m, n, grid);
        }
        int count = 0;
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(grid[i][j] == 1) {
                    count++;
                }
            }
        }
        return count;
    }
    private void dfs(int ro, int co, int rows, int cols, int[][] grid) {
        if(ro < 0 || co <0 || ro >= rows || co >= cols || grid[ro][co] == 0) {
            return;
        }
        grid[ro][co] = 0;
        dfs(ro-1, co, rows, cols, grid);
        dfs(ro+1, co, rows, cols, grid);
        dfs(ro, co-1, rows, cols, grid);
        dfs(ro, co+1, rows, cols, grid);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna