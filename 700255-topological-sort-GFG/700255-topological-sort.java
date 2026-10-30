class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        Queue<Integer> q = new LinkedList<>();
        int[] indeg = new int[n];
        for(int i=0; i<n; i++) {
            for(int j: adj.get(i)) {
                indeg[j]++;
            }
        }
        
        for(int i=0; i<n; i++) {
            if(indeg[i] == 0) q.offer(i);
        }
        
        ArrayList<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);
            for(int i: adj.get(node)) {
                indeg[i]--;
                if(indeg[i] == 0) {
                    q.add(i);
                }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna