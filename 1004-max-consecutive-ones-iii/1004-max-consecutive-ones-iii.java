
class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;

        // l and r represent the boundaries of the current sliding window.
        int l = 0;
        int r = 0;

        // Stores the maximum length of a valid window found so far.
        // A valid window contains at most k zeros, since we can flip
        // those zeros to ones.
        int ans = 0;

        // Tracks the number of zeros in the current window [l, r].
        int countZeros = 0;

        // Expand the window by moving the right pointer across the array.
        while (r < n) {

            // Include nums[r] in the current window.
            // If it is zero, increment the zero count; otherwise, add 0.
            countZeros += nums[r] == 0 ? 1 : 0;

            // If the window contains more than k zeros, it is invalid.
            // Shrink the window from the left until it contains at most k zeros.
            while (countZeros > k) {

                // If the element being removed is zero, update the zero count.
                if (nums[l] == 0) {
                    countZeros--;
                }

                // Exclude nums[l] from the window by moving the left pointer.
                l++;
            }

            // The window is now valid because it contains at most k zeros.
            // Its length is r - l + 1.
            // Update ans if this window is longer than the previous maximum.
            ans = countZeros <= k ? Math.max(ans, r - l + 1) : ans;

            // Move the right pointer forward to include the next element.
            r++;
        }

        // Return the length of the longest subarray containing at most k zeros.
        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna