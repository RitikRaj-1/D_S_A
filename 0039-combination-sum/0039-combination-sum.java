class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        findCombs(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    private void findCombs(int ind, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds) {
        if(ind == arr.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        if(arr[ind] <= target) {
            ds.add(arr[ind]);
            findCombs(ind, arr, target-arr[ind], ans, ds); //don't skip and keep this
            ds.remove(ds.size()-1);
        }
        findCombs(ind+1, arr, target, ans, ds); //skip this and go to next one
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna