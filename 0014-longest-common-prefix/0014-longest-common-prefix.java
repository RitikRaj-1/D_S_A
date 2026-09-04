class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];
        for(int i=1; i<strs.length; i++) {
            while(!strs[i].startsWith(first)) {
                first = first.substring(0, first.length()-1);
                if(first.length() == 0) return "";
            }
        }
        return first;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna