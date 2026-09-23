class Solution {

    public void nextPermutation(int[] nums) {

        int ind = -1;
        int n = nums.length;

        // Step 1: Find the first index from the right where
        // nums[i] < nums[i + 1].
        //
        // This is the "break point". Everything after this index
        // is in non-increasing (descending) order.
        //
        // Example:
        // [1, 2, 5, 4, 3]
        //       ^
        //      ind = 1 because 2 < 5
        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] < nums[i + 1]) {
                ind = i;
                break;
            }
        }

        // Step 2: If no break point exists, the entire array
        // is in descending order.
        //
        // Example:
        // [5, 4, 3, 2, 1]
        //
        // This is the largest possible permutation, so the next
        // permutation is the smallest one: the ascending order.
        if (ind == -1) {
            reverse(0, n - 1, nums);
            return;
        }

        // Step 3: Find the smallest element greater than nums[ind]
        // from the right side.
        //
        // Since the portion after 'ind' is in descending order,
        // the first element greater than nums[ind] from the right
        // is the correct element to swap with.
        //
        // Example:
        // [1, 2, 5, 4, 3]
        //     ^        ^
        //    ind      3 > 2
        //
        // Swap 2 and 3:
        // [1, 3, 5, 4, 2]
        for (int i = n - 1; i >= 0; i--) {

            if (nums[i] > nums[ind]) {
                swap(i, ind, nums);
                break;
            }
        }

        // Step 4: The portion after 'ind' is still in descending
        // order after the swap.
        //
        // To get the SMALLEST possible permutation greater than
        // the original, reverse this portion to make it ascending.
        //
        // [1, 3, 5, 4, 2]
        //       ^^^^^^^^^
        //       reverse
        //
        // Result:
        // [1, 3, 2, 4, 5]
        reverse(ind + 1, n - 1, nums);

        return;
    }

    // Swaps two elements in the array.
    private void swap(int i, int j, int[] arr) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Reverses the elements between 'left' and 'right'.
    private void reverse(int left, int right, int[] nums) {

        while (left < right) {

            swap(left, right, nums);

            left++;
            right--;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna