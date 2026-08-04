1class Solution {
2    public int findDuplicate(int[] nums) {
3        Set<Integer> set = new HashSet<>();
4        for (int i: nums) {
5            if (!set.add(i)) {
6                return i;
7            }
8        }
9        return 0;
10    }
11}