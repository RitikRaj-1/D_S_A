class Solution {

    public int findKthLargest(int[] nums, int k) {

        // Convert Kth largest into its 0-based index
        // in ascending order.
        int target = nums.length - k;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            // Choose middle element as pivot
            int pivot = nums[left + (right - left) / 2];

            int i = left;
            int j = right;

            // Partition around pivot
            while (i <= j) {

                while (nums[i] < pivot) {
                    i++;
                }

                while (nums[j] > pivot) {
                    j--;
                }

                if (i <= j) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;

                    i++;
                    j--;
                }
            }

            // Now:
            // [left ... j] <= pivot
            // [i ... right] >= pivot

            if (target <= j) {
                // Target is in the left partition
                right = j;
            }
            else if (target >= i) {
                // Target is in the right partition
                left = i;
            }
            else {
                // Target lies between j and i,
                // so it has been found.
                return nums[target];
            }
        }

        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna