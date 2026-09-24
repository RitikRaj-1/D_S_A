class Solution {

    public int subarraySum(int[] nums, int k) {

        // Map stores:
        // prefix sum -> number of times that prefix sum has occurred.
        //
        // Example:
        // If prefix sum 3 has occurred 2 times,
        // map will contain: {3 -> 2}
        HashMap<Integer, Integer> map = new HashMap<>();

        // We consider prefix sum = 0 to have occurred once
        // before processing any element.
        //
        // This is important for subarrays that start from index 0.
        //
        // Example:
        // nums = [3], k = 3
        //
        // Current prefix = 3
        // prefix - k = 3 - 3 = 0
        //
        // Since 0 is already in the map, we know that
        // [3] is a valid subarray.
        map.put(0, 1);

        int prefix = 0;
        int count = 0;

        for (int i : nums) {

            // Calculate the prefix sum up to the current element.
            prefix += i;

            // Suppose:
            //
            // current prefix sum = prefix
            //
            // We want a subarray whose sum is k.
            //
            // If an earlier prefix sum was:
            //
            // previousPrefix = prefix - k
            //
            // then:
            //
            // prefix - previousPrefix = k
            //
            // Therefore, every occurrence of (prefix - k)
            // represents one subarray whose sum is k.
            if (map.containsKey(prefix - k)) {

                // Add the frequency because the same prefix sum
                // may have occurred multiple times.
                //
                // Each occurrence gives us a different subarray.
                count += map.get(prefix - k);
            }

            // Store the current prefix sum in the map.
            //
            // If it has appeared before, increase its frequency.
            // Otherwise, add it with frequency 1.
            map.put(prefix, map.getOrDefault(prefix, 0) + 1);
        }

        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna