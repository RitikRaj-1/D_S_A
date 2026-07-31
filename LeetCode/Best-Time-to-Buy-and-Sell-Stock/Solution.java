1class Solution {
2    public int maxProfit(int[] prices) {
3        int min = Integer.MAX_VALUE;
4        int profit = Integer.MIN_VALUE;
5        int n = prices.length;
6        for (int i=0; i<n; i++) {
7            min = Math.min(min, prices[i]);
8            profit = Math.max(profit, prices[i] - min);
9        }
10        return profit;
11    }
12}