1class Solution {
2    public int majorityElement(int[] nums) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4        int maxEl = 0;
5        int maxfreq = 0;
6        for (int i: nums) {
7            map.put(i, map.getOrDefault(i, 0) + 1);
8            int val = map.get(i);
9            if (val > maxfreq) {
10                maxEl = i;
11                maxfreq = val;
12            }
13        }
14
15        // for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
16        //     int val = entry.getValue();
17        //     int key = entry.getKey();
18        //     if (val > maxfreq) {
19        //         maxEl = key;
20        //         maxfreq = val;
21        //     }
22        // }
23        return maxEl;
24    }
25}