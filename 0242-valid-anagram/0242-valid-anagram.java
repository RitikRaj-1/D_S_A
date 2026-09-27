class Solution {

    public boolean isAnagram(String s, String t) {

        // Frequency array for characters.
        // We will add frequencies from s and subtract frequencies from t.
        //
        // If s and t are anagrams, every frequency should cancel out
        // and all values in this array should finally become 0.
        int[] freq = new int[256];

        int m = s.length();
        int n = t.length();

        // Anagrams must contain exactly the same number of characters.
        // If lengths are different, they cannot be anagrams.
        if (m != n) return false;

        /*
         * Since m == n, both strings have the same length.
         *
         * For every position:
         *   - Increment the frequency of the character from s.
         *   - Decrement the frequency of the character from t.
         *
         * Example:
         * s = "anagram"
         * t = "nagaram"
         *
         * The frequencies of every character will cancel out to 0.
         */
        for (int i = 0; i < Math.max(m, n); i++) {

            // Add the character's frequency from s.
            if (i < m) {
                freq[s.charAt(i)]++;
            }

            // Subtract the character's frequency from t.
            if (i < n) {
                freq[t.charAt(i)]--;
            }
        }

        /*
         * If s and t are anagrams, every character must have appeared
         * the same number of times in both strings.
         *
         * Therefore, every frequency difference must be 0.
         */
        for (int i : freq) {
            if (i != 0) {
                return false;
            }
        }

        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna