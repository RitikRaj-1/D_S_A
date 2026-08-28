class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(char c: s.toCharArray()) {
            if(st.isEmpty()) {
                st.push(c);
                continue;
            }
            char top = st.peek();
            if((top=='(' && c==')') || (top=='{' && c=='}') || (top=='[' && c==']')) {
                st.pop();
                continue;
            }
            st.push(c);
        }
        return st.isEmpty();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna