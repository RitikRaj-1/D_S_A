class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        // Count subarrays with exactly k odd numbers by subtracting:
        // subarrays with at most (k - 1) odd numbers from those
        // with at most k odd numbers.
        return exactSubArray(nums, k) - exactSubArray(nums, k - 1);
    }

    private int exactSubArray(int[] nums, int k) {
        int l = 0, r = 0;       // Sliding window boundaries.
        int n = nums.length;
        int count = 0;          // Number of odd elements in the current window.
        int total = 0;          // Total subarrays with at most k odd numbers.

        while (r < n) {
            // Include nums[r] in the window.
            // Increase count only if the current number is odd.
            count += nums[r] % 2 != 0 ? 1 : 0;

            // If the window contains more than k odd numbers,
            // shrink it from the left until it becomes valid.
            while (count > k && l <= r) {
                // Remove the contribution of nums[l] before moving
                // the left boundary forward.
                count -= nums[l] % 2 != 0 ? 1 : 0;
                l++;
            }

            // Every subarray ending at r and starting anywhere from
            // l to r contains at most k odd numbers.
            // There are (r - l + 1) such subarrays.
            total += (r - l + 1);

            // Expand the window to include the next element.
            r++;
        }

        // Return the total number of subarrays with at most k odd numbers.
        return total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna