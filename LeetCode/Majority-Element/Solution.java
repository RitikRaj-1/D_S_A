1class Solution {
2    public int majorityElement(int[] nums) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4        int maxEl = 0;
5        int maxfreq = 0;
6        for (int i: nums) {
7            int val = map.getOrDefault(i, 0) + 1;
8            map.put(i, val);
9            if (val > maxfreq) {
10                maxEl = i;
11                maxfreq = val;
12            }
13        }
14        return maxEl;
15    }
16}