1class Solution {
2    public int maxSubArray(int[] nums) {
3        int n = nums.length;
4        if (n == 1) return nums[0];
5        int max = Integer.MIN_VALUE;
6        int sum = 0;
7        for (int i: nums) {
8            sum += i;
9            if(sum > max) {
10                max = sum;
11            }
12            if(sum < 0) sum=0;
13        }
14        return max;
15    }
16}