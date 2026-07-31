1class Solution {
2    public List<List<Integer>> generate(int n) {
3        List<List<Integer>> rows = new ArrayList<>();
4        for (int i=1; i<=n; i++) {
5            int r = i-1;
6            List<Integer> list = new ArrayList<>();
7            for (int j=0; j<=r; j++) {
8                if (j==0 || j==r) {
9                    list.add(1);
10                    continue;
11                }
12              int prevRow = i-2;
13              int prevNum = rows.get(prevRow).get(j-1);
14              int nextNum = rows.get(prevRow).get(j);
15              int num = prevNum + nextNum;
16              list.add(num);
17        }
18        rows.add(list);
19        }
20        return rows;
21    }
22}