
class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;

        // Maintains the product of the current subarray while traversing
        // from left to right. This helps find maximum products that occur
        // when we exclude negative elements from the beginning.
        int prefix = 1;

        // Maintains the product of the current subarray while traversing
        // from right to left. This helps find maximum products that occur
        // when we exclude negative elements from the end.
        int suffix = 1;

        // Store the maximum product found so far.
        // Initialize with MIN_VALUE because the array might contain
        // only negative numbers, so the answer itself could be negative.
        int ans = Integer.MIN_VALUE;

        // Traverse the array from both ends simultaneously.
        for (int i = 0; i < n; i++) {

            // If the previous prefix product is zero, a zero has
            // broken the current subarray. Reset to 1 so the next
            // multiplication starts a new subarray after that zero.
            if (prefix == 0) {
                prefix = 1;
            }

            // Apply the same reset to the suffix product.
            // IMPORTANT: Reset suffix here, not prefix.
            if (suffix == 0) {
                suffix = 1;
            }

            // Extend the current subarray from the left by including
            // nums[i] in the running product.
            prefix *= nums[i];

            // Extend the current subarray from the right.
            // (n - 1 - i) visits indices n-1, n-2, ..., 0.
            suffix *= nums[n - 1 - i];

            // A negative number can make a product negative, but a
            // later negative number can turn it positive again.
            // Checking both prefix and suffix helps capture the maximum
            // product regardless of where negative numbers occur.
            ans = Math.max(ans, Math.max(prefix, suffix));
        }

        // Return the largest contiguous-subarray product found.
        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna