
class Solution {
    public int longestSubarray(int[] arr, int k) {
        int n = arr.length;

        // Stores the cumulative sum of elements from index 0 to i.
        int sum = 0;

        // Stores the maximum length of a subarray whose sum equals k.
        int maxlen = 0;

        // Maps each prefix sum to the earliest index where it occurred.
        // Keeping the earliest index helps us find the longest subarray.
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            // Add the current element to calculate the prefix sum
            // from index 0 through the current index i.
            sum += arr[i];

            // If the prefix sum itself equals k, then the subarray
            // from index 0 to i has sum k and length i + 1.
            if (sum == k) {
                maxlen = i + 1;
            }

            // We need a subarray with sum k.
            // Since sum is the prefix sum up to index i, we look for
            // an earlier prefix sum equal to (sum - k).
            // Subtracting that earlier prefix sum leaves a subarray
            // whose sum is exactly k.
            int rem = sum - k;

            // If this prefix sum was seen earlier at index j,
            // then the subarray from j + 1 to i has sum k.
            // Its length is i - j.
            if (map.containsKey(rem)) {
                maxlen = Math.max(maxlen, i - map.get(rem));
            }

            // Store the prefix sum only if it has not been seen before.
            // Keeping its earliest index maximizes the length of any
            // valid subarray ending at a future index.
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        // Return the length of the longest subarray whose sum is k.
        return maxlen;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna