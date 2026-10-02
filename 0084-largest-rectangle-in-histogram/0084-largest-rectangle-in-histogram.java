class Solution {

    public int largestRectangleArea(int[] heights) {

        /*
         * For every index i:
         *
         * nse[i] = index of the first smaller element on the RIGHT
         * pse[i] = index of the first smaller element on the LEFT
         *
         * These two boundaries tell us how far heights[i]
         * can extend while still using heights[i] as the
         * minimum height of the rectangle.
         */
        int[] nse = nextSmallerElement(heights);
        int[] pse = prevSmallerElement(heights);

        int ans = 0;
        int n = heights.length;

        for (int i = 0; i < n; i++) {

            /*
             * The rectangle with heights[i] as its height can
             * extend from:
             *
             *     pse[i] + 1  --->  nse[i] - 1
             *
             * Therefore:
             *
             * width = nse[i] - pse[i] - 1
             *
             * area = height × width
             */
            int width = nse[i] - pse[i] - 1;
            int area = heights[i] * width;

            // Keep the maximum rectangle area found so far.
            ans = Math.max(ans, area);
        }

        return ans;
    }


    public int[] nextSmallerElement(int[] nums) {

        /*
         * Stack stores INDICES, not the actual values.
         *
         * We need indices because later we use them to calculate
         * the width of the rectangle.
         *
         * We traverse from RIGHT to LEFT because we are looking
         * for the next smaller element on the right.
         */
        Stack<Integer> st = new Stack<>();

        int n = nums.length;

        // ans[i] will store the index of the next smaller
        // element to the right of index i.
        int[] ans = new int[n];

        for (int i = n - 1; i >= 0; i--) {

            /*
             * Remove all elements that are greater than or equal
             * to nums[i].
             *
             * They cannot be the next smaller element because:
             *
             * 1. They are not smaller than nums[i].
             * 2. A smaller element closer to i is more useful.
             */
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            /*
             * If the stack is empty, there is no smaller element
             * to the right.
             *
             * Use n as the boundary because n represents the
             * position immediately after the last valid index.
             */
            if (st.isEmpty()) {
                ans[i] = n;
            } else {

                /*
                 * The element at the top of the stack is the
                 * nearest smaller element on the right.
                 */
                ans[i] = st.peek();
            }

            // Add the current index so it can be considered
            // for elements to its left.
            st.push(i);
        }

        return ans;
    }


    public int[] prevSmallerElement(int[] nums) {

        /*
         * Stack stores INDICES rather than values.
         *
         * We traverse from LEFT to RIGHT because we are looking
         * for the previous smaller element on the left.
         */
        Stack<Integer> st = new Stack<>();

        int n = nums.length;

        // ans[i] will store the index of the previous smaller
        // element to the left of index i.
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {

            /*
             * Remove all elements that are greater than or equal
             * to nums[i].
             *
             * They cannot be the previous smaller element because
             * they are not smaller than the current element.
             */
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            /*
             * If the stack is empty, there is no smaller element
             * to the left.
             *
             * Use -1 as the boundary because -1 represents the
             * position immediately before the first valid index.
             */
            if (st.isEmpty()) {
                ans[i] = -1;
            } else {

                /*
                 * The element at the top of the stack is the
                 * nearest smaller element on the left.
                 */
                ans[i] = st.peek();
            }

            // Add the current index so it can be considered
            // for elements to its right.
            st.push(i);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna