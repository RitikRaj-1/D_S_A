class Solution {
    public int romanToInt(String s) {
        int n = s.length();
        int res = 0;
        for (int i = 0; i < n; i++) {
            char curr = s.charAt(i);
            if (i < n - 1 && value(curr) < value(s.charAt(i + 1))) {
                res -= value(s.charAt(i));
            } else {
                res += value(curr);
            }
        }
        return res;
    }

    private int value(char c) {
        switch (c) {
            case 'M' : return 1000;
            case 'V' : return 5;
            case 'X' : return 10;
            case 'L' : return 50;
            case 'C' : return 100;
            case 'D' : return 500;
            case 'I' : return 1;
            default: return 0;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna