class Solution {

    public List<List<String>> groupAnagrams(String[] strs) {

        /*
         * Key   -> frequency signature of the characters
         * Value -> all strings having the same frequency signature
         *
         * Anagrams always have the same frequency of every character,
         * so they will generate the same key.
         */
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {

            // Generate a frequency-based key for the current string.
            // For example, "eat" and "tea" will generate the same key.
            String countString = countChars(s);

            /*
             * Get the existing list corresponding to this frequency key.
             * If the key does not exist, create a new empty list.
             */
            List<String> list = map.getOrDefault(
                countString,
                new ArrayList<>()
            );

            // Add the current string to its corresponding anagram group.
            list.add(s);

            // Store the updated list back in the map.
            map.put(countString, list);
        }

        // The map's values contain all the groups of anagrams.
        List<List<String>> ans = new ArrayList<>();

        for (Map.Entry<String, List<String>> entry : map.entrySet()) {

            // Add each anagram group to the final answer.
            ans.add(entry.getValue());
        }

        return ans;
    }

    public String countChars(String s) {

        /*
         * count[i] represents the frequency of the character
         * ('a' + i).
         *
         * count[0] -> frequency of 'a'
         * count[1] -> frequency of 'b'
         * ...
         * count[25] -> frequency of 'z'
         */
        int[] count = new int[26];

        for (char c : s.toCharArray()) {

            /*
             * Convert the character into an index.
             *
             * 'a' - 'a' = 0
             * 'b' - 'a' = 1
             * ...
             * 'z' - 'a' = 25
             */
            count[c - 'a']++;
        }

        /*
         * Arrays.toString() converts the CONTENTS of the array
         * into a String.
         *
         * This String acts as the HashMap key.
         *
         * Example:
         * "eat" -> [1, 0, 0, 0, 1, ..., 1, ...]
         * "tea" -> [1, 0, 0, 0, 1, ..., 1, ...]
         *
         * Therefore, anagrams get the same key.
         */
        return Arrays.toString(count);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna