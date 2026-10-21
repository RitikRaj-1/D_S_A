class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // Find the maximum number of bananas in any pile.
        // Koko never needs to eat faster than this because
        // she can finish even the largest pile in one hour.
        int maximum = Integer.MIN_VALUE;

        for (int i : piles) {
            maximum = Math.max(i, maximum);
        }

        // Search for the minimum possible eating speed.
        // The minimum speed is 1 banana per hour, and the
        // maximum useful speed is the size of the largest pile.
        int low = 1;
        int high = maximum;

        // Store the smallest valid eating speed found so far.
        int ans = Integer.MAX_VALUE;

        // Use binary search to find the minimum feasible speed.
        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Calculate the total hours needed to finish all piles
            // when Koko eats 'mid' bananas per hour.
            int currHours = calcuateHours(piles, mid);

            // If all piles can be finished within h hours,
            // this speed is feasible. Try a smaller speed
            // to find the minimum valid answer.
            if (currHours <= h) {
                ans = Math.min(ans, mid);
                high = mid - 1;
            } else {
                // This speed is too slow because it takes more
                // than h hours. Increase the eating speed.
                low = mid + 1;
            }
        }

        // Return the minimum eating speed that allows Koko
        // to finish all piles within the given time limit.
        return ans;
    }

    private int calcuateHours(int[] piles, double rate) {
        int total = 0;

        // Calculate the hours required for each pile.
        for (int i : piles) {
            // Koko cannot eat from multiple piles in the same hour.
            // Therefore, even if a pile takes a fraction of an hour,
            // it requires a whole hour: ceil(pile size / eating rate).
            total += Math.ceil((double) i / rate);
        }

        // Return the total hours required to finish every pile.
        return total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna