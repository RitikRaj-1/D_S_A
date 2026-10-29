class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        int[][] vis = new int[m][n];
        for(int i=0; i<n; i++) {
            dfs(0, i, m, n, board, vis);
            dfs(m-1, i, m, n, board, vis);
        }
        for(int i=0; i<m; i++) {
            dfs(i, 0, m, n, board, vis);
            dfs(i, n-1, m, n, board, vis);
        }

        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(vis[i][j] == 0) {
                    board[i][j] = 'X';
                }
            }
        }
    }

    private void dfs(int r, int c, int rows, int cols, char[][] board, int[][] vis) {
        if(r < 0 || r >= rows || c < 0 || c >= cols || vis[r][c] == 1 || board[r][c] == 'X') {
            return;
        }
        vis[r][c] = 1;
        dfs(r-1, c, rows, cols, board, vis);
        dfs(r+1, c, rows, cols, board, vis);
        dfs(r, c-1, rows, cols, board, vis);
        dfs(r, c+1, rows, cols, board, vis);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna