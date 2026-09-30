class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums1.length;
        int[] ans = new int[n];
        for(int i: nums2) {
            while(!st.isEmpty() && st.peek() < i) {
                map.put(st.pop(), i);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            map.put(st.pop(), -1);
        }
        for(int i=0; i<n; i++) {
            ans[i] = map.get(nums1[i]);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna