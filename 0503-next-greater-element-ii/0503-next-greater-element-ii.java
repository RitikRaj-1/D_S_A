class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;

        // Monotonic stack that stores potential next greater elements
        // in decreasing order, with the greatest useful candidate on top.
        Stack<Integer> st = new Stack<>();

        // ans[i] will store the next greater element for nums[i].
        // If no greater element exists, the answer will be -1.
        int[] ans = new int[n];

        // Traverse 2 * n elements to simulate a circular array.
        // The second pass lets us consider elements at the beginning
        // of the array as possible greater elements for elements near the end.
        for (int i = 2 * n - 1; i >= 0; i--) {

            // i % n maps the current index back into the original array.
            // Remove elements that are less than or equal to the current value,
            // because they cannot be its next strictly greater element.
            while (!st.isEmpty() && st.peek() <= nums[i % n]) {
                st.pop();
            }

            // Only store answers during the second pass over the array
            // (i < n), when we are processing each original index.
            if (i < n) {
                // If the stack is empty, no greater element exists.
                // Otherwise, the top of the stack is the next greater element.
                ans[i] = st.isEmpty() ? -1 : st.peek();
            }

            // Push the current value so it can serve as a potential
            // next greater element for elements processed earlier.
            st.push(nums[i % n]);
        }

        // Return the next-greater-element result for every array position.
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna