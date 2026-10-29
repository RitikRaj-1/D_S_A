class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] ans = new int[m][n];
        int[][] vis = new int[m][n];
        Queue<Pair> q = new LinkedList<>();
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(mat[i][j] == 0) {
                    q.add(new Pair(i, j, 0));
                    vis[i][j] = 1;
                }
            }
        }

        int[] delrow = {-1,1,0,0};
        int[] delcol = {0,0,-1,1};
        while(!q.isEmpty()) {
            Pair p = q.poll();
            int r = p.ro;
            int c = p.co;
            int d = p.dist;
            ans[r][c] = d;
            for(int i=0; i<4; i++) {
                int nrow = r + delrow[i];
                int ncol = c + delcol[i];
                if(nrow >= 0 && nrow < m && ncol >= 0 && ncol < n && vis[nrow][ncol] == 0) {
                    q.offer(new Pair(nrow, ncol, d+1));
                    vis[nrow][ncol] = 1;
                }
            }
        }
        return ans;
    }
}

class Pair {
    int ro;
    int co;
    int dist;

    Pair(int r, int c, int d) {
        this.ro = r;
        this.co = c;
        this.dist = d;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna