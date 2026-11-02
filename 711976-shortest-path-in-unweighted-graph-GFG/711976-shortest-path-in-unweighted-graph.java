class Solution {
    public int shortestPath(int V, int[][] edges, int src, int dest) {
        // code here
        List<List<Integer>> adj = new ArrayList<>();
        int[] dist = new int[V];
        for(int i=0; i<V; i++) {
            adj.add(new ArrayList<>());
        }
        
        for(int i=0; i<edges.length; i++) {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        
        Arrays.fill(dist, (int) 1e9);
        
        Queue<Integer> q = new LinkedList<>();
        dist[src] = 0;
        q.offer(src);
        while(!q.isEmpty()) {
            int node = q.poll();
            for(int i: adj.get(node)) {
                if(dist[i] > dist[node] + 1) {
                    dist[i] = dist[node] + 1;
                    q.offer(i);
                }
            }
        }
        return dist[dest] == 1e9 ? -1 : dist[dest];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna