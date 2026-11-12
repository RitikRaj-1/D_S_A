class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[][] dist = new int[n+1][n+1];
        for(int[] i: dist) {
            Arrays.fill(i, Integer.MAX_VALUE);
        }
        for(int i=0; i<times.length; i++) {
            int u = times[i][0];
            int v = times[i][1];
            int wt = times[i][2];
            dist[u][v] = wt;
        }
        for(int i=0; i<=n; i++) dist[i][i] = 0;

        for(int via=0; via<=n; via++) {
            for(int i=0; i<=n; i++) {
                for(int j=0; j<=n; j++) {
                    if(dist[i][via] == Integer.MAX_VALUE || dist[via][j] == Integer.MAX_VALUE) continue;
                    dist[i][j] = Math.min(dist[i][j], dist[i][via] + dist[via][j]);
                }
            }
        }
        int minTime = 0;
        for(int i=1; i<=n; i++) {
            if(dist[k][i] == Integer.MAX_VALUE) return -1;
            minTime = Math.max(minTime, dist[k][i]); 
        }
        return minTime;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna