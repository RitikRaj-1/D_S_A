class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        func(0, new ArrayList<Integer>(), ans, nums);
        return ans;
    }
    void func(int ind, List<Integer> ds, List<List<Integer>> ans, int[] nums) {
        ans.add(new ArrayList<Integer>(ds));
        for(int i=ind; i<nums.length; i++) {
            if (i != ind && nums[i] == nums[i-1]) continue;
            ds.add(nums[i]);
            func(i+1, ds, ans, nums);
            ds.remove(ds.size()-1);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna