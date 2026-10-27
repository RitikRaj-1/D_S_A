class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] seen = new int[n];
        int count=0;
        for(int i=0; i<n; i++) {
            if(seen[i] != 1) {
                count++;
                dfs(i, seen, isConnected);
            }
        }
        return count;
    }
    private void dfs(int curr, int[] seen, int[][] isConnected){
        seen[curr] = 1;
        for(int i=0; i<isConnected[curr].length; i++) {
            if(curr != i && isConnected[curr][i] == 1 && seen[i] != 1) {
                dfs(i, seen, isConnected);
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna