class Solution {
    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        // code here
        int n=val.length;
        Knap[] knaps = new Knap[n];
        for (int i=0; i<n; i++) {
            Knap newKnap = new Knap(val[i], wt[i]);
            knaps[i] = newKnap;
        }
        Arrays.sort(knaps, (a, b) -> Double.compare((double) b.val / b.wt, (double) a.val / a.wt));
        double ans = 0.0;
        for (Knap knap: knaps) {
            int currWt = knap.wt;
            int currVal = knap.val;
            double frac = 0.0;
            if(currWt > capacity) {
                frac = (double) capacity/currWt;
                ans += frac*currVal;
                break;
            } else {
                ans += currVal;
                capacity -= currWt;
            }
        }
        return ans;
    }
}

class Knap {
    int val;
    int wt;
    
    public Knap(int val, int wt) {
        this.val = val;
        this.wt = wt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna