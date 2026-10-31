class Solution {
    public boolean canFinish(int n, int[][] pre) {
        List<List<Integer>> adj = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<pre.length; i++) {
            adj.get(pre[i][1]).add(pre[i][0]);
        }

        int[] indeg = new int[n];
        for(int i=0; i<n; i++) {
            for(Integer j: adj.get(i)) {
                indeg[j]++;
            }
        }

        for(int i=0; i<n; i++) {
            if(indeg[i] == 0) {
                q.offer(i);
            }
        }

        ArrayList<Integer> topo = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.poll();
            topo.add(node);
            for(int i: adj.get(node)) {
                indeg[i]--;
                if(indeg[i] == 0) {
                    q.offer(i);
                }
            }
        }

        return topo.size() == n;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna