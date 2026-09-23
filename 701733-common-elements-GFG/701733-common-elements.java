class Solution {
    public static ArrayList<Integer> commonElements(int a[], int b[]) {
        // code here
        Arrays.sort(a);
        Arrays.sort(b);
        ArrayList<Integer> arr = new ArrayList<>();
        int ind1 = 0;
        int ind2 = 0;
        while(ind1 < a.length && ind2 < b.length) {
            if(a[ind1] == b[ind2]) {
                arr.add(a[ind1]);
                ind1++;
                ind2++;
            }
            else if(a[ind1] < b[ind2]) {
                ind1++;
            } else {
                ind2++;
            }
        }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna