class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] adj = new int[n][n];
        for(int[] i: adj) {
            Arrays.fill(i, Integer.MAX_VALUE);
        }
        for(int i=0; i<edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];
            adj[u][v] = wt;
            adj[v][u] = wt;
        }
        for(int i=0; i<n; i++) adj[i][i] = 0;
        for(int k=0; k<n; k++) {
            for(int i=0; i<n; i++) {
                for(int j=0; j<n; j++) {
                    if(adj[i][k] == Integer.MAX_VALUE || adj[k][j] == Integer.MAX_VALUE) continue;
                    adj[i][j] = Math.min(adj[i][j], adj[i][k] + adj[k][j]);
                }
            }
        }
        int cityCnt = n;
        int cityNo = -1;
        for(int city=0; city<n; city++) {
            int cnt = 0;
            for(int adjCity=0; adjCity<n; adjCity++) {
                if(adj[city][adjCity] <= distanceThreshold) cnt++;
            }
            if(cnt <= cityCnt) {
                cityCnt = cnt;
                cityNo = city;
            }
        }
        return cityNo;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna