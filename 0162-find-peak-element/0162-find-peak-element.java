class Solution {

    public int findPeakElement(int[] nums) {

        int n = nums.length;

        // If there is only one element, it is automatically a peak.
        //
        // Also check the first element:
        // If nums[0] > nums[1], then nums[0] is a peak because
        // there is no element to its left.
        //
        // Example:
        // [5, 3, 2]
        //  ↑
        // peak
        if (n == 1 || nums[0] > nums[1]) {
            return 0;
        }

        // Check the last element.
        //
        // If nums[n-1] > nums[n-2], then the last element is a peak
        // because there is no element to its right.
        //
        // Example:
        // [1, 2, 5]
        //       ↑
        //      peak
        if (nums[n - 1] > nums[n - 2]) {
            return n - 1;
        }

        // Since we have already checked the first and last elements,
        // we only need to search between them.
        int low = 1;
        int high = n - 2;

        while (low <= high) {

            int mid = (low + high) / 2;

            // Check whether nums[mid] is greater than both
            // its neighbors.
            //
            // If yes, nums[mid] is a peak.
            //
            // Example:
            // [1, 3, 5, 2, 1]
            //       ↑
            //      mid
            //
            // 5 > 3 and 5 > 2
            if (nums[mid] > nums[mid + 1]
                    && nums[mid] > nums[mid - 1]) {

                return mid;
            }

            // If nums[mid] > nums[mid + 1], we know that we are
            // going DOWN as we move from mid to mid + 1.
            //
            // Therefore, there must be a peak on the LEFT side
            // (including potentially mid, although mid itself
            // was already checked).
            //
            // Example:
            //
            //       mid
            //        ↓
            // [1, 5, 4, 3, 2]
            //     ↑
            //     peak exists on the left
            //
            // So move to the left half.
            else if (nums[mid] > nums[mid + 1]) {
                high = mid - 1;
            }

            // If nums[mid] < nums[mid + 1], we are going UP
            // as we move towards the right.
            //
            // Therefore, a peak must exist somewhere on the
            // RIGHT side.
            //
            // Example:
            //
            //       mid
            //        ↓
            // [1, 2, 3, 5, 4]
            //           ↑
            //          peak
            //
            // So move to the right half.
            else if (nums[mid] < nums[mid + 1]) {
                low = mid + 1;
            }
        }

        // This should normally never be reached for a valid
        // peak-element problem because at least one peak is
        // guaranteed to exist.
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna