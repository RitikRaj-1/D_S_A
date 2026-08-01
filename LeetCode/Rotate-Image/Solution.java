1class Solution {
2    public void rotate(int[][] matrix) {
3        int n = matrix.length;
4        for (int i = 0; i < n; i++) {
5            for (int j = i+1; j < n; j++) {
6                swap(matrix, i, j);
7            }
8        }
9        int left = 0;
10        int right = n-1;
11        while (left < right) {
12            swapCols(matrix, left, right);
13            left++;
14            right--;
15        }
16    }
17
18    private void swap(int[][] arr, int i, int j) {
19        int k = arr[i][j];
20        arr[i][j] = arr[j][i];
21        arr[j][i] = k;
22    }
23
24    private void swapCols(int[][] arr, int col1, int col2) {
25        for (int r = 0; r < arr[0].length; r++) {
26            int k = arr[r][col1];
27            arr[r][col1] = arr[r][col2];
28            arr[r][col2] = k;
29        }
30    }
31}