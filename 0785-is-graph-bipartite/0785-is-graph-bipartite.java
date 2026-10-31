class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);

        for(int i=0; i<n; i++) {
            if(color[i] == -1) {
                if(!dfs(i, 0, color, graph)) return false;
            }
        }
        return true;
    }

    private boolean dfs(int node, int col, int[] color, int[][] graph) {
        color[node] = col;
        for(int i: graph[node]) {
            if(color[i] == -1) {
                if(!dfs(i, 1-col, color, graph)) return false;
            } else if(color[i] == col) return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna