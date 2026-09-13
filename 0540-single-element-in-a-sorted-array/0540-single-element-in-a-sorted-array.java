class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int low = 1;
        int high = nums.length - 2;
        if (n == 1)
            return nums[0];
        if (nums[0] != nums[1])
            return nums[0];
        if (nums[n - 1] != nums[n - 2])
            return nums[n - 1];
        while (low < high) {
            int mid = (low + high) / 2;
            boolean odd = (mid % 2 != 0);
            int midPlus1 = mid + 1;
            int midMinus1 = mid - 1;
            if (nums[mid] != nums[midPlus1] && nums[mid] != nums[midMinus1]) {
                return nums[mid];
            }
            //checking for the left half, if following conditions satisfy then it means we are on the left of the single element
            if ((odd && nums[midMinus1] == nums[mid]) ||
                    (!odd && nums[mid] == nums[midPlus1])) {
                low = mid + 1;
            }
            //checking for the right half, if following conditions satisfy then it means we are on the right of the single element
            else if ((odd && nums[midPlus1] == nums[mid]) ||
                    (!odd && nums[mid] == nums[midMinus1])) {
                high = mid;
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna