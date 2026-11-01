class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        int[] vis = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<n; i++) {
            if(vis[i] == 0) {
                dfs(i, vis, adj, st);
            }
        }
        ArrayList<Integer> topo = new ArrayList<>();
        while(!st.isEmpty()) {
            topo.add(st.pop());
        }
        return topo;
    }
    private void dfs(int node, int[] vis, ArrayList<ArrayList<Integer>> adj, Stack<Integer> st) {
        vis[node] = 1;
        for(int i: adj.get(node)) {
            if(vis[i] == 0) {
                dfs(i, vis, adj, st);
            }
        }
        st.push(node);
        return;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna