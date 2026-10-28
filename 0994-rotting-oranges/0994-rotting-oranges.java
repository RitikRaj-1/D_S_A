class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] vis = new int[m][n];
        Queue<Pair> q = new LinkedList<>();
        int countFresh = 0;
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(grid[i][j] == 2) {
                    q.offer(new Pair(i, j, 0));
                    vis[i][j] = 2;
                } else if(grid[i][j] == 1) {
                    countFresh++;
                }
            }
        }
        int[] delRow = {-1,1,0,0};
        int[] delCol = {0,0,-1,1};
        int count=0;
        int tmax = 0;

        while(!q.isEmpty()) {
            Pair p = q.poll();
            int row = p.first;
            int col = p.second;
            int time = p.third;
            tmax = Math.max(tmax, time);
            for(int i=0; i<4; i++) {
                int nrow = row + delRow[i];
                int ncol = col + delCol[i];
                if(nrow >= 0 && nrow < m && ncol >= 0 && ncol < n && vis[nrow][ncol] == 0 && grid[nrow][ncol] == 1) {
                    vis[nrow][ncol] = 2;
                    q.offer(new Pair(nrow, ncol, time+1));
                    count++;
                }
            }
        }
        if(countFresh != count) return -1;
        return tmax;
    }
}

class Pair {
    int first;
    int second;
    int third;

    Pair(int f, int s, int t) {
        this.first = f;
        this.second = s;
        this.third = t;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna