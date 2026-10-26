class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        boolean[] seen = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();
        ArrayList<Integer> ans = new ArrayList<>();
        q.offer(0);
        seen[0] = true;
        while(!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);
            for(Integer i: adj.get(node)) {
                if(seen[i] != true) {
                    seen[i] = true;
                    q.offer(i);
                }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna