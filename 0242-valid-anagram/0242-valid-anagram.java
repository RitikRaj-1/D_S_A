class Solution {
    public boolean isAnagram(String s, String t) {
        int[] freq = new int[26];
        for(char c: t.toCharArray()) {
            freq[c-'a']++;
        }
        for(char c: s.toCharArray()) {
            freq[c-'a']--;
        }
        return !Arrays.stream(freq).anyMatch((a) -> a != 0);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna