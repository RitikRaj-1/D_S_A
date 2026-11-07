class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (grid[0][0] == 1 || grid[m-1][n-1] == 1) return -1;
        if (m == 1 && n == 1) return 1;
        Queue<Tuple> q = new LinkedList<>();
        int[][] dist = new int[m][n];
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                dist[i][j] = (int) 1e9;
            }
        }
        dist[0][0] = 1;
        q.offer(new Tuple(0, 0, 1));
        int[] dr = {-1,-1,-1,0,0,1,1,1};
        int[] dc = {-1,0,1,-1,1,-1,0,1};
        while(!q.isEmpty()) {
            Tuple tup = q.poll();
            int x = tup.f;
            int y = tup.s;
            int dis = tup.t;
            for(int i=0; i<8; i++) {
                int newr = x + dr[i];
                int newc = y + dc[i];
                if(newr >= 0 && newr < m && newc >= 0 && newc < n && grid[newr][newc] == 0 && 
                dist[newr][newc] > 1 + dis) {
                    dist[newr][newc] = 1 + dis;
                    if(newr == m-1 && newc == n-1) return dis+1;
                    q.offer(new Tuple(newr, newc, dis+1));
                }
            }
        }
        return -1;
    }
}

class Tuple {
    int f;
    int s;
    int t;

    Tuple(int f, int s, int t) {
        this.f = f;
        this.s = s;
        this.t = t;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna