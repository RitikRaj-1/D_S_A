class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int prod = 1;
        for(int i=0; i<n; i++) {
            ans[i] = prod;
            prod *= nums[i];
        }
        prod = 1;
        for(int i=n-1; i>=0; i--) {
            ans[i] *= prod;
            prod *= nums[i];
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna