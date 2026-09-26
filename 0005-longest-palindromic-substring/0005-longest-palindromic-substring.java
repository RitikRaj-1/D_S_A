class Solution {

    public String longestPalindrome(String s) {

        int n = s.length();

        // Stores the longest palindromic substring found so far.
        StringBuilder res = new StringBuilder();

        // Length of the longest palindrome found so far.
        int resLen = 0;

        // Every character can be the center of a palindrome.
        for (int i = 0; i < n; i++) {

            /*
             * Case 1: Odd-length palindrome
             *
             * Example: "racecar"
             *              ^
             *             i
             *
             * The palindrome expands around a single character.
             */
            int l = i;
            int r = i;

            /*
             * Expand outward as long as:
             * 1. l and r are within the string
             * 2. Characters at l and r are equal
             *
             * If they are equal, s[l...r] is a palindrome.
             */
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {

                // Check whether the current palindrome is longer
                // than the longest palindrome found so far.
                if ((r - l + 1) > resLen) {

                    // Remove the previously stored result.
                    res.setLength(0);

                    // Store the current palindromic substring.
                    // substring's end index is exclusive, so use r + 1.
                    res.append(s.substring(l, r + 1));

                    // Update the maximum palindrome length.
                    resLen = r - l + 1;
                }

                // Expand the palindrome one position to the left.
                l--;

                // Expand the palindrome one position to the right.
                r++;
            }


            /*
             * Case 2: Even-length palindrome
             *
             * Example: "abba"
             *             ^^
             *           center
             *
             * Here there are TWO characters at the center.
             */
            l = i;
            r = i + 1;

            // Expand around the gap between i and i + 1.
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {

                // Check whether the current palindrome is longer
                // than the longest palindrome found so far.
                if ((r - l + 1) > resLen) {

                    // Remove the previously stored result.
                    res.setLength(0);

                    // Store the current palindromic substring.
                    res.append(s.substring(l, r + 1));

                    // Update the maximum palindrome length.
                    resLen = r - l + 1;
                }

                // Expand outward from the center.
                l--;
                r++;
            }
        }

        // Return the longest palindromic substring found.
        return res.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna