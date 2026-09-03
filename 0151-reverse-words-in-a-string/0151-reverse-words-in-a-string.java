class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        int n = s.length();
        int i = n-1;
        StringBuilder ans = new StringBuilder();
        while(i >= 0) {
            while(s.charAt(i) == ' '){
                i--;
            }
            if(i < 0) break;
            int end = i;
            while(i >= 0 && s.charAt(i) != ' ') {
                i--;
            }
            ans.append(s, i+1, end+1);
            ans.append(" ");
        }
        if(ans.length() > 0) {
            ans.setLength(ans.length()-1);
        }
        return ans.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna