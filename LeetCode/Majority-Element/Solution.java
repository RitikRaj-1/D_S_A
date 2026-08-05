1class Solution {
2    public int majorityElement(int[] nums) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4        int maxEl = 0;
5        int maxfreq = 0;
6        for (int i: nums) {
7            int val = map.getOrDefault(i, 0) + 1;
8            map.put(i, val);
9            maxEl = val > maxfreq ? i : maxEl;
10            maxfreq = val > maxfreq ? val : maxfreq;
11        }
12        return maxEl;
13    }
14}