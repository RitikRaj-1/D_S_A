class Solution {
    public int[] findOrder(int numCourses, int[][] pre) {
        int n = pre.length;
        List<List<Integer>> adj  = new ArrayList<>();
        int[] indeg = new int[numCourses];
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<n; i++) {
            adj.get(pre[i][1]).add(pre[i][0]);
            indeg[pre[i][0]]++;
        }

        for(int i=0; i<indeg.length; i++) {
            if(indeg[i] == 0) q.offer(i);
        }

        List<Integer> topo = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.poll();
            topo.add(node);
            for(int i: adj.get(node)) {
                indeg[i]--;
                if(indeg[i] == 0) q.offer(i);
            }
        }
        int[] ans = topo.stream().mapToInt(Integer::intValue).toArray();
        return topo.size() == numCourses ? ans : new int[0];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna