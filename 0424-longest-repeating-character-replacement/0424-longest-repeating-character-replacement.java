
class Solution {
    public int characterReplacement(String s, int k) {
        // l and r represent the boundaries of the current sliding window.
        int l = 0;
        int r = 0;

        // Stores the highest frequency of any single character
        // within the current window. This tells us the minimum number
        // of characters we need to replace to make the window uniform.
        int maxFreq = 0;

        // Stores the maximum valid window length found so far.
        int maxLen = 0;

        // Frequency array for uppercase English letters ('A' to 'Z').
        // For example, freq[0] counts 'A', freq[1] counts 'B', etc.
        int[] freq = new int[26];

        // Expand the sliding window by moving the right pointer.
        while (r < s.length()) {

            // Convert the current character into an array index:
            // 'A' -> 0, 'B' -> 1, ..., 'Z' -> 25.
            int pos = s.charAt(r) - 'A';

            // Include the current character in the window by
            // increasing its frequency.
            freq[pos]++;

            // Update the highest frequency of any character seen
            // in the current window.
            maxFreq = Math.max(maxFreq, freq[pos]);

            // Window length = r - l + 1.
            // To make every character in the window identical,
            // we keep the most frequent character and replace all others.
            // Required replacements = window length - maxFreq.
            //
            // If this exceeds k, the window is invalid, so shrink it
            // from the left by removing one character.
            if ((r - l + 1) - maxFreq > k) {
                freq[s.charAt(l) - 'A']--;
                l++;
            }

            // If the window requires at most k replacements,
            // it is valid. Update the maximum valid window length.
            if ((r - l + 1) - maxFreq <= k) {
                maxLen = Math.max(maxLen, r - l + 1);
            }

            // Move right forward to process the next character.
            r++;
        }

        // Return the longest substring that can be made to contain
        // only one repeated character using at most k replacements.
        return maxLen;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna