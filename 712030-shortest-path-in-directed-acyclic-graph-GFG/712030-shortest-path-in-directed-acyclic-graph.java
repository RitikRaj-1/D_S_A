class Solution {
    public ArrayList<Integer> shortestPath(int V, int[][] edges) {
        // Code here
        List<List<Pair>> adj = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        int[] vis = new int[V];
        ArrayList<Integer> dist = new ArrayList<>(Collections.nCopies(V, (int) 1e9));
        for(int i=0; i<V; i++) {
            adj.add(new ArrayList<Pair>());
        }
        
        for(int i=0; i<edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];
            
            adj.get(u).add(new Pair(v, w));
        }
        
        for(int i=0; i<V; i++) {
            if(vis[i] == 0) {
                topoSort(i, vis, st, adj);
            }
        }
        dist.set(0, 0);
        while(!st.isEmpty()) {
            int node = st.pop();
            for(Pair i: adj.get(node)) {
                int v = i.f;
                int w = i.s;
                dist.set(v, Math.min(dist.get(v), dist.get(node) + w));
            }
        }
        
        for(int i=0; i<dist.size(); i++) {
            if(dist.get(i) == 1e9) {
                dist.set(i, -1);
            }
        }
        return dist;
    }
    private void topoSort(int node, int[] vis, Stack<Integer> st, List<List<Pair>> adj) {
        vis[node] = 1;
        for(Pair i: adj.get(node)) {
            int v = i.f;
            if(vis[v] == 0) {
                topoSort(v, vis, st, adj);
            }
        }
        st.push(node);
    }
}
class Pair {
    int f;
    int s;
    
    Pair(int f, int s) {
        this.f = f;
        this.s = s;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna