class Solution {

    public int maxSubArray(int[] nums) {

        // Stores the sum of the current subarray.
        int sum = 0;

        // Stores the maximum subarray sum found so far.
        //
        // We initialize it to Integer.MIN_VALUE because
        // the array can contain all negative numbers.
        //
        // Example:
        // [-5, -2, -8]
        // Answer = -2
        int max = Integer.MIN_VALUE;

        int n = nums.length;

        for (int i : nums) {

            // Add the current element to the current subarray sum.
            sum += i;

            // Update the maximum sum found so far.
            //
            // We do this BEFORE resetting sum because the current
            // subarray itself could be the maximum subarray.
            max = Math.max(sum, max);

            // If the current sum becomes negative, we discard
            // the current subarray.
            //
            // Why?
            // A negative sum can only decrease the sum of any
            // future subarray.
            //
            // So it is always better to start a new subarray
            // from the next element.
            if (sum < 0) {
                sum = 0;
            }
        }

        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna