class Solution {
    public int minSteps(int[] arr, int start, int end) {
        // code here
        Queue<Pair> q = new LinkedList<>();
        int[] dist = new int[1000];
        Arrays.fill(dist, (int) 1e9);
        dist[start] = 0;
        q.offer(new Pair(start, 0));
        
        while(!q.isEmpty()) {
            Pair p = q.poll();
            int node = p.first;
            int steps = p.second;
            
            for(int i: arr) {
                int num = (node * i) % 1000;
                if(num == end) return Math.min(dist[num], steps + 1);
                if(dist[num] > steps + 1) {
                    dist[num] = steps + 1;
                    q.offer(new Pair(num, steps+1));
                }
                
            }
        }
        return -1;
    }
}

class Pair {
    int first;
    int second;

    Pair(int f, int s) {
        this.first = f;
        this.second = s;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna