class Solution {
    public ArrayList<Integer> subsetSums(int[] arr) {
        // code here
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<Integer>();
        recur(0, 0, n, arr, ans);
        return ans;        
    }
    
    void recur(int i, int sum, int n, int[] arr, ArrayList<Integer> sums) {
        if (i == n) {
            sums.add(sum);
            return;
        }
        
        recur(i+1, sum+arr[i], n, arr, sums);
        recur(i+1, sum, n, arr, sums);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna