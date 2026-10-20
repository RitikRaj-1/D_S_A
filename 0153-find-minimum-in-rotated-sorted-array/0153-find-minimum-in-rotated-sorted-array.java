class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int low = 0;
        int high = n - 1;

        // Store the smallest element found so far.
        int ans = Integer.MAX_VALUE;

        // Continue searching while the search range is not empty.
        while (low <= high) {
            int mid = (low + high) / 2;

            // If the left portion is sorted, its smallest element
            // is nums[low], because elements are in ascending order.
            if (nums[low] <= nums[mid]) {

                // Update the minimum using the first element
                // of this sorted portion.
                ans = Math.min(nums[low], ans);

                // The minimum of this portion has been considered.
                // Search the remaining right portion for a smaller value.
                low = mid + 1;

            } else {
                // Otherwise, the left portion is not sorted normally,
                // which means the rotation point (and potentially
                // the minimum) lies between low and mid.

                // nums[mid] is a candidate for the minimum.
                ans = Math.min(nums[mid], ans);

                // Continue searching the left portion, including
                // the possibility that the minimum lies before mid.
                high = mid - 1;
            }
        }

        // Return the smallest element found during binary search.
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna