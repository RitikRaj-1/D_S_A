class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<List<Integer>> adjRev = new ArrayList<>();
        int n = graph.length;
        int[] indeg = new int[n];
        Queue<Integer> q = new LinkedList<>();
        List<Integer> safeNodes = new ArrayList<>();
        for(int i=0; i<n; i++) adjRev.add(new ArrayList<>());
        for(int i=0; i<n; i++) {
            for(int j: graph[i]) {
                adjRev.get(j).add(i);
                indeg[i]++;
            }
        }

        for(int i=0; i<n; i++) {
            if(indeg[i] == 0) {
                q.offer(i);
            }
        }

        while(!q.isEmpty()) {
            int node = q.poll();
            safeNodes.add(node);
            for(int i: adjRev.get(node)) {
                indeg[i]--;
                if(indeg[i] == 0) q.offer(i);
            }
        }

        Collections.sort(safeNodes);
        return safeNodes;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna