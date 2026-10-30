class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
        // code here
        int n = adj.size();
        int[] vis = new int[n];
        int[] pathVis = new int[n];
        for(int i=0; i<n; i++) {
            if(vis[i] == 0) {
                if(dfs(i, vis, pathVis, adj)) return true;
            }
        }
        return false;
    }
    private boolean dfs(int node, int[] vis, int[] pathVis, ArrayList<ArrayList<Integer>> adj) {
        vis[node] = 1;
        pathVis[node] = 1;
        for(int i:adj.get(node)) {
            if(vis[i] == 0) {
                if(dfs(i, vis, pathVis, adj)) return true;
            } else if(pathVis[i] != 0) return true;
        }
        pathVis[node] = 0;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna