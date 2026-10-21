class Solution {
    public int aggressiveCows(int[] arr, int k) {
        // Sort stall positions so we can greedily place each cow
        // in the earliest available stall that satisfies the distance.
        Arrays.sort(arr);

        // The first and last elements represent the extreme stall positions.
        int maximum = arr[arr.length - 1];
        int minimum = arr[0];

        // Store the maximum feasible minimum distance found so far.
        int ans = 0;

        // The minimum possible distance is 1.
        int low = 1;

        // The maximum possible distance cannot exceed the distance
        // between the first and last stalls.
        int high = maximum - minimum;

        // Use binary search to find the largest feasible minimum distance.
        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Check whether all cows can be placed with at least
            // 'mid' distance between every pair of consecutive cows.
            if (canPlace(arr, mid, k)) {
                // This distance is feasible, so save it as a candidate.
                ans = mid;

                // Try a larger distance to maximize the minimum separation.
                low = mid + 1;
            } else {
                // This distance is too large to place all cows.
                // Try a smaller distance.
                high = mid - 1;
            }
        }

        // Return the largest minimum distance for which placement is possible.
        return ans;
    }

    private boolean canPlace(int[] arr, int dist, int cows) {
        int n = arr.length;

        // Place the first cow in the first stall.
        int count = 1;

        // Track the position of the most recently placed cow.
        int last = arr[0];

        // Greedily place each remaining cow in the earliest stall
        // that is at least 'dist' away from the last placed cow.
        for (int i = 1; i < n; i++) {
            if (arr[i] - last >= dist) {
                count++;          // Successfully place another cow.
                last = arr[i];    // Update the last occupied position.
            }
        }

        // If we placed at least the required number of cows,
        // the proposed minimum distance is feasible.
        return count >= cows;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna