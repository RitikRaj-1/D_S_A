class Solution {
    public int minPlatform(int arr[], int dep[]) {
       Arrays.sort(arr);
       Arrays.sort(dep);
       
       int i=0;
       int j=0;
       
       int n = arr.length;
       int plat = 0;
       int ans = 0;
       while(i<n && j<n) {
           if (arr[i] <= dep[j]) {
               plat++;
               i++;
               ans = Math.max(ans, plat);
           } else {
               plat--;
               j++;
           }
       }
       return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna