class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        StringBuilder res = new StringBuilder();
        int reslen = 0;
        for(int i=0; i<n; i++) {
            int l = i;
            int r = i;
            while(l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if((r-l+1) > reslen) {
                    res.setLength(0);
                    res.append(s.substring(l, r+1));
                    reslen = res.length();
                }
                l--;
                r++;
            }
            l = i;
            r = i+1;
            while(l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if((r-l+1) > reslen) {
                    res.setLength(0);
                    res.append(s.substring(l, r+1));
                    reslen = res.length();
                }
                l--;
                r++;
            }
        }
        return res.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna