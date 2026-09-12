class Solution {
    public int median(int[][] mat) {
        // code here
        // List<Integer> flatList = Arrays
        // .stream(mat)
        // .flatMapToInt(x -> Arrays.stream(x))
        // .sorted()
        // .boxed().toList();
        
        // return flatList.get((int) flatList.size()/2);
        
        int rows = mat.length;
        int col = mat[0].length;
        int low = mat[0][0];
        int high = mat[0][col-1];
        
        for(int i=1; i<rows; i++) {
            low = Math.min(low, mat[i][0]);
            high = Math.max(high, mat[i][col-1]);
        }
        
        while(low < high) {
            int mid = (low+high)/2;
            int count = 0;
            
            for(int i=0; i<rows; i++) {
                count += countLess(mat[i], mid);
            }
            
            if(count < (rows*col + 1)/2) {
                low = mid+1;
            } else {
                high = mid;
            }
        }
        return low;
    }
    
    private int countLess(int[] row, int upperBound) {
        int l = 0;
        int h = row.length;
        while(l < h) {
            int m = (l+h)/2;
            if(row[m] <= upperBound) {
                l = m+1;
            } else {
                h = m;
            }
        }
        return l;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna