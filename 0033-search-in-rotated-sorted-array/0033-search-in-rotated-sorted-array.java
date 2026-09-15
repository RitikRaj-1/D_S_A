class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        if(n == 1 && nums[0] == target) return 0;
        if(n == 1 && nums[0] != target) return -1;
        int low = 0;
        int high = n-1;
        while(low <= high) {
            int mid = (low + high)/2;
            if(nums[mid] == target) return mid;
            if(nums[low] <= nums[mid]) { //check to find out if the left half is sorted or not
                if(target >= nums[low] && nums[mid] >= target) { //check if the target is in the sorted left half or not
                    high = mid-1;
                } else {
                    low = mid+1;
                }
            } else { //check to find out if the right half is sorted or not
                if(target >= nums[mid] && nums[high] >= target) { //check if the target is in the sorted right half or not
                    low = mid+1;
                } else {
                    high = mid-1;
                }
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna