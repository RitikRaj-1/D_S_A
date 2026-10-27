class Solution {
    public int findCircleNum(int[][] isConnected) {
        List<List<Integer>> adjls = new ArrayList<>();
        int n = isConnected.length;
        int[] seen = new int[n];
        for(int i=0; i<n; i++) {
            adjls.add(new ArrayList<Integer>());
        }
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                if(isConnected[i][j] == 1 && i != j) {
                    if(!adjls.get(i).contains(j)) adjls.get(i).add(j);
                    if(!adjls.get(j).contains(i)) adjls.get(j).add(i);
                }
            }
        }
        int count=0;
        for(int i=0; i<n; i++) {
            if(seen[i] != 1) {
                count++;
                dfs(i, seen, adjls);
            }
        }
        return count;
    }
    private void dfs(int curr, int[] seen, List<List<Integer>> adjls){
        seen[curr] = 1;
        for(int i: adjls.get(curr)) {
            if(seen[i] != 1) {
                dfs(i, seen, adjls);
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna