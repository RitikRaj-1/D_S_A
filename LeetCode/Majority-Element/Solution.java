1class Solution {
2    public int majorityElement(int[] nums) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4        int maxEl = 0;
5        int maxfreq = 0;
6        for (int i: nums) {
7            map.put(i, map.getOrDefault(i, 0) + 1);
8        }
9
10        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
11            int val = entry.getValue();
12            int key = entry.getKey();
13            if (val > maxfreq) {
14                maxEl = key;
15                maxfreq = val;
16            }
17        }
18        return maxEl;
19    }
20}