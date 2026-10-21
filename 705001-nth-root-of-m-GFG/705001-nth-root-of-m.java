class Solution {
    public int nthRoot(int n, int m) {
        if(m == 0) return 0;
        if(m == 1) return 1;
        int low = 1;
        int high = m;
        while(low <= high) {
            int mid = (low + high)/2;
            int res = (int) Math.pow(mid, n);
            if(res == m) {
                return mid;
            } else if(res < m) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna