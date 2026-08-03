1class Solution {
2    public int missingNumber(int[] nums) {
3        int n = nums.length;
4       long sumn =  (n*(n+1))/2;
5       long sum = 0l;
6       for (int i: nums) {
7        sum += i;
8       }
9       return (int) (sumn-sum);
10    }
11}