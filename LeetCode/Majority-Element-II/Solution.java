1class Solution {
2    public List<Integer> majorityElement(int[] nums) {
3        List<Integer> ans = new ArrayList<>();
4        int candidate1 = 1000000001;
5        int candidate2 = 1000000001;
6        int count1 = 0;
7        int count2 = 0;
8        int limit = nums.length / 3;
9        for (int i : nums) {
10            if (i == candidate1) {
11                count1++;
12            } else if (i == candidate2) {
13                count2++;
14            } else if (count1 == 0) {
15                candidate1 = i;
16                count1 = 1;
17            } else if (count2 == 0) {
18                candidate2 = i;
19                count2 = 1;
20            } else {
21                count1--;
22                count2--;
23            }
24        }
25        count1 = 0;
26        count2 = 0;
27        for (int i : nums) {
28            if (i == candidate1)
29                count1++;
30            else if (i == candidate2)
31                count2++;
32        }
33        System.out.println(limit);
34        System.out.println(candidate1);
35        System.out.println(count1);
36        if (count1 > limit) {
37            ans.add(candidate1);
38        }
39        if (count2 > limit) {
40            ans.add(candidate2);
41        }
42        return ans;
43    }
44}