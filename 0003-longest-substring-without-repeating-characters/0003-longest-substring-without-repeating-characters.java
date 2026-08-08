class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] freq = new int[256];
        Arrays.fill(freq, -1);
        int n = s.length();
        int left = 0;
        int right = 0;
        int maxlen = 0;
        while (right < n) {
            char c = s.charAt(right);
            if (freq[c] >= left) {
                left = freq[c] + 1;
            }
            int len = right - left + 1;
            maxlen = Math.max(len, maxlen);
            freq[c] = right;
            right++;
        }
        return maxlen;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna