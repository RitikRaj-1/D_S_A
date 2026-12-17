class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        for(int i=n-1; i>=0; i--) {
            int el = arr[i];
            if(st.isEmpty()) {
                st.push(el);
            } else {
                if(st.peek() <= el) {
                    list.add(st.pop());
                    st.push(el);
                }
            }
        }
        while(!st.isEmpty()) {
            list.add(st.pop());
        }
        Collections.reverse(list);
        return list;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
