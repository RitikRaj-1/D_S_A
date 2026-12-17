class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int p = 0;
        int j=1;
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                ans[p] = nums[i];
                p += 2;
            } else {
                ans[j] = nums[i];
                j += 2;
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna