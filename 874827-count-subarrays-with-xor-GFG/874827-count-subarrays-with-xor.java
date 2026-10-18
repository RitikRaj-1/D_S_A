
class Solution {
    public long subarrayXor(int arr[], int k) {

        // Stores how many times each prefix XOR has occurred.
        // Key   -> prefix XOR value
        // Value -> frequency of that prefix XOR
        Map<Integer, Integer> map = new HashMap<>();

        int n = arr.length;

        // XOR of all elements from index 0 to the current index.
        int xor = 0;

        // Total number of subarrays whose XOR equals k.
        long count = 0;

        for (int i = 0; i < n; i++) {

            // Calculate the prefix XOR from index 0 to i.
            xor ^= arr[i];

            // If the prefix XOR itself equals k, then the subarray
            // from index 0 to i has XOR equal to k.
            if (xor == k) {
                count++;
            }

            // Let previous prefix XOR be P.
            //
            // XOR of subarray (j + 1 ... i) = P ^ xor.
            // We want this subarray XOR to equal k:
            //
            // P ^ xor = k
            //
            // XOR both sides with xor:
            // P = xor ^ k
            //
            // Therefore, remXor is the prefix XOR we need to find
            // among previously encountered prefix XOR values.
            int remXor = xor ^ k;

            // Every previous occurrence of remXor identifies a
            // subarray ending at i whose XOR equals k.
            // Add its frequency because multiple valid subarrays
            // may end at the current index.
            if (map.containsKey(remXor)) {
                count += map.get(remXor);
            }

            // Record the current prefix XOR for future subarrays.
            // Increment its frequency if it has already occurred.
            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }

        return count;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna