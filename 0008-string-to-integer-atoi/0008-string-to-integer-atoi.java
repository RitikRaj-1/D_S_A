class Solution {
    public int myAtoi(String s) {
        int i=0;
        s = s.trim();
        int n = s.length();
        if(n == 0) return 0;
        int result = 0;
        boolean isnegative = false;
        if(s.charAt(i) == '-' || s.charAt(i) == '+') {
            isnegative = s.charAt(i) == '-';
            i++;
        }
        while (i < n) {
            int val = s.charAt(i) - '0';
            if(val < 0 || val > 9) break;
            if(result > (Integer.MAX_VALUE - val) / 10) {
                return isnegative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result = result*10 + val;
            i++;
        }
        return isnegative ? -result : result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna