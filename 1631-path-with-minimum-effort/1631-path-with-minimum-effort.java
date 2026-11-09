class Solution {
    public int minimumEffortPath(int[][] heights) {
        PriorityQueue<Tuple> pq = new PriorityQueue<>((a, b) -> a.d - b.d);
        int m = heights.length;
        int n = heights[0].length;
        int[][] dist = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = (int) 1e9;
            }
        }
        dist[0][0] = 0;
        pq.offer(new Tuple(0, 0, 0));
        int[] dr = { 0, 0, -1, 1 };
        int[] dc = { -1, 1, 0, 0 };
        while (!pq.isEmpty()) {
            Tuple tp = pq.poll();
            int row = tp.r;
            int col = tp.c;
            int d = tp.d;

            if (row == m - 1 && col == n - 1)
                return d;

            for (int i = 0; i < 4; i++) {
                int nrow = row + dr[i];
                int ncol = col + dc[i];

                if (nrow >= 0 && nrow < m && ncol >= 0 && ncol < n) {
                    int newEffort = Math.max(Math.abs(heights[nrow][ncol] - heights[row][col]), d);
                    if (dist[nrow][ncol] > newEffort) {
                        dist[nrow][ncol] = newEffort;
                        pq.offer(new Tuple(nrow, ncol, newEffort));
                    }
                }
            }
        }
        return -1;
    }
}

class Tuple {
    int r;
    int c;
    int d;

    Tuple(int r, int c, int d) {
        this.r = r;
        this.c = c;
        this.d = d;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna