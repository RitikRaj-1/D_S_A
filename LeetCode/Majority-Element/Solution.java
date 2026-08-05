1class Solution {
2    public int majorityElement(int[] nums) {
3        int candidate = 0;
4        int count = 0;
5
6        for (int i: nums) {
7            if (count == 0) {
8                candidate = i;
9            }
10
11            if (i == candidate) count++;
12            else count--;
13        }
14        return candidate;
15    }
16}