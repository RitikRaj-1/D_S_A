class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length()][text2.length()];
        for(int[] i: dp) {
            Arrays.fill(i, -1);
        }
        return lcs(text1.length()-1, text2.length()-1, text1, text2, dp);
    }
    private int lcs(int ind1, int ind2, String text1, String text2, int[][] dp){

        if(ind1 < 0 || ind2 < 0) return 0;

        if(dp[ind1][ind2] != -1) {
            return dp[ind1][ind2];
        }

        if(text1.charAt(ind1) == text2.charAt(ind2)) {
            return dp[ind1][ind2] = 1 + lcs(ind1-1, ind2-1, text1, text2, dp);
        }

        return dp[ind1][ind2] = Math.max(lcs(ind1, ind2-1, text1, text2, dp), lcs(ind1-1, ind2, text1, text2, dp));
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna