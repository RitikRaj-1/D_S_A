class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        // Count subarrays whose sum is at most 'goal'.
        int sumToGoal = sumExactGoal(nums, goal);

        // Count subarrays whose sum is at most 'goal - 1'.
        int sumToGoalPrev = sumExactGoal(nums, goal - 1);

        // Subtracting these counts leaves only subarrays
        // whose sum is exactly equal to 'goal'.
        return sumToGoal - sumToGoalPrev;
    }

    private int sumExactGoal(int[] nums, int goal) {
        // A negative goal is impossible because nums contains
        // only non-negative values (typically 0s and 1s).
        if (goal < 0) return 0;

        int l = 0;           // Left boundary of the sliding window.
        int r = 0;           // Right boundary of the sliding window.
        int n = nums.length;
        int sum = 0;         // Sum of elements inside the current window.
        int count = 0;       // Total subarrays with sum <= goal.

        while (r < n) {
            // Include the current element in the window.
            sum += nums[r];

            // If the window sum exceeds the goal, shrink it
            // from the left until its sum becomes valid.
            while (sum > goal && l <= r) {
                sum -= nums[l];
                l++;
            }

            // Every subarray ending at index 'r' and starting
            // anywhere from 'l' to 'r' has sum <= goal.
            // Number of such subarrays = r - l + 1.
            count += (r - l + 1);

            // Move the right boundary to process the next element.
            r++;
        }

        // Return the total number of subarrays with sum <= goal.
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna