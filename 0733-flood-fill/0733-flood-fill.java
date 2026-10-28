class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;
        int startColor = image[sr][sc];
        if(startColor == color) return image;
        dfs(startColor, color, m, n, sr, sc, image);
        return image;
    }
    private void dfs(int start, int color, int rows, int cols, int ro, int co, int[][] image) {
        if(ro < 0 || co < 0 || ro >= rows || co >= cols || image[ro][co] != start) {
            return;
        }
        image[ro][co] = color;
        dfs(start, color, rows, cols, ro-1, co, image);
        dfs(start, color, rows, cols, ro+1, co, image);
        dfs(start, color, rows, cols, ro, co-1, image);
        dfs(start, color, rows, cols, ro, co+1, image);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna