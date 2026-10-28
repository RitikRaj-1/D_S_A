class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] visited = new int[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (visited[i][j] != 1 && grid[i][j] == '1') {
                    bfs(i, j, visited, grid);
                    count++;
                }
            }
        }
        return count;
    }

    private void bfs(int row, int col, int[][] visited, char[][] grid) {
        visited[row][col] = 1;
        Queue<Pair> q = new ArrayDeque<>();
        q.add(new Pair(row, col));
        int m = grid.length;
        int n = grid[0].length;
        while (!q.isEmpty()) {
            Pair rowCol = q.poll();
            int currRow = rowCol.first;
            int currCol = rowCol.second;
            int[] dRow = { -1, 1, 0, 0 };
            int[] dCol = { 0, 0, -1, 1 };
            for (int i = 0; i < 4; i++) {
                int nRow = currRow + dRow[i];
                int nCol = currCol + dCol[i];
                if (nRow >= 0 && nRow < m && nCol >= 0 && nCol < n && grid[nRow][nCol] == '1'
                        && visited[nRow][nCol] != 1) {
                    visited[nRow][nCol] = 1;
                    q.add(new Pair(nRow, nCol));
                }

            }
        }
    }
}

class Pair {
    int first;
    int second;

    Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna