
class Solution {
    public int numberOfSubstrings(String s) {

        // Stores the most recent index of each character:
        // lastSeen[0] -> last index of 'a'
        // lastSeen[1] -> last index of 'b'
        // lastSeen[2] -> last index of 'c'
        int[] lastSeen = new int[3];

        // Initialize all positions to -1, indicating that
        // none of the characters has been encountered yet.
        Arrays.fill(lastSeen, -1);

        // Stores the total number of substrings containing
        // at least one 'a', one 'b', and one 'c'.
        int count = 0;

        // Traverse the string and treat each index i as the
        // ending position of the substrings we want to count.
        for (int i = 0; i < s.length(); i++) {

            // Convert the current character into an array index:
            // 'a' -> 0, 'b' -> 1, 'c' -> 2.
            int pos = s.charAt(i) - 'a';

            // Update the most recent occurrence of this character.
            lastSeen[pos] = i;

            // A valid substring ending at i is possible only if
            // all three characters have appeared at least once.
            if (lastSeen[0] != -1 &&
                lastSeen[1] != -1 &&
                lastSeen[2] != -1) {

                // The earliest of the three most recent positions
                // determines how far left a substring can start
                // while still containing 'a', 'b', and 'c'.
                //
                // If the earliest position is m, valid starting
                // indices are 0, 1, 2, ..., m.
                // Therefore, there are m + 1 valid substrings
                // ending at the current index i.
                count = count + (1 + Math.min(
                    lastSeen[0],
                    Math.min(lastSeen[1], lastSeen[2])
                ));
            }
        }

        // Return the total number of valid substrings.
        return count;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna