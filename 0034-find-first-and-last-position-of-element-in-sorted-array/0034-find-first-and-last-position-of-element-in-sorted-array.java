class Solution {

    public int[] searchRange(int[] nums, int target) {

        // lowerBound gives the FIRST index where:
        // nums[index] >= target
        //
        // If target exists, this will be the first occurrence
        // of target.
        int low = lowerBound(nums, target);

        // upperBound gives the FIRST index where:
        // nums[index] > target
        //
        // Therefore, the last occurrence of target will be
        // one position before the upper bound.
        int high = upperBound(nums, target) - 1;

        // If lowerBound points outside the array OR the element
        // at lowerBound is not equal to target, then target
        // doesn't exist in the array.
        //
        // Example:
        // nums = [1, 2, 3, 4]
        // target = 5
        //
        // lowerBound(5) = 4 (nums.length)
        if (low == nums.length || nums[low] != target) {
            return new int[]{-1, -1};
        }

        // low  = first occurrence of target
        // high = last occurrence of target
        return new int[]{low, high};
    }

    // Finds the FIRST index where nums[index] >= target.
    //
    // Example:
    // nums = [1, 2, 2, 2, 4]
    // target = 2
    //
    // lowerBound = 1
    //
    // Because index 1 is the first position where
    // nums[index] >= 2.
    int lowerBound(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;

        // If no element >= target exists,
        // the answer will be nums.length.
        //
        // Example:
        // [1, 2, 3], target = 5
        // lowerBound = 3
        int ans = nums.length;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (nums[mid] >= target) {

                // nums[mid] satisfies the condition.
                // So mid could be our answer.
                ans = mid;

                // But there might be another element satisfying
                // the condition further to the LEFT.
                //
                // Therefore, continue searching in the left half.
                high = mid - 1;

            } else {

                // nums[mid] < target.
                //
                // We need an element >= target, so we must
                // search on the RIGHT side.
                low = mid + 1;
            }
        }

        return ans;
    }

    // Finds the FIRST index where nums[index] > target.
    //
    // Example:
    // nums = [1, 2, 2, 2, 4]
    // target = 2
    //
    // upperBound = 4
    //
    // Because nums[4] = 4, which is the first element > 2.
    int upperBound(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;

        // If no element > target exists,
        // the answer will be nums.length.
        int ans = nums.length;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (nums[mid] > target) {

                // nums[mid] satisfies the condition.
                // So mid could be our answer.
                ans = mid;

                // But there might be another element > target
                // further to the LEFT.
                //
                // Continue searching for the first such element.
                high = mid - 1;

            } else {

                // nums[mid] <= target.
                //
                // We need an element strictly greater than target,
                // so search on the RIGHT side.
                low = mid + 1;
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna