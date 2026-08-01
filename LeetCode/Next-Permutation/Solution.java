1class Solution {
2    public void nextPermutation(int[] nums) {
3        int ind = -1;
4        int n = nums.length;
5        if (n == 1) return;
6        for (int i=n-2; i>=0; i--) {
7            if (nums[i] < nums[i+1]) {
8                ind = i;
9                break;
10            }
11        }
12        if (ind == -1) {
13            reverse(nums, 0, n-1);
14            return;
15        }
16        for(int i=n-1; i>=ind; i--) {
17            if (nums[i] > nums[ind]) {
18                swap(nums, ind, i);
19                break;
20            }
21        }
22        reverse(nums, ind+1, n-1);
23        return;
24    }
25
26    private void swap(int[] arr, int i, int j) {
27        int k = arr[i];
28        arr[i] = arr[j];
29        arr[j] = k;
30    }
31
32    private void reverse(int[] arr, int left, int right) {
33        while(left < right) {
34            swap(arr, left, right);
35            left++;
36            right--;
37        }
38    }
39}