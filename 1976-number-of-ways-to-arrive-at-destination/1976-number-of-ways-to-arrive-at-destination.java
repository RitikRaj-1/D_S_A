class Solution {
    public int countPaths(int n, int[][] roads) {
        int m = roads.length;
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i=0; i<n; i++) adj.add(new ArrayList<>());
        for(int i=0; i<m; i++) {
            adj.get(roads[i][0]).add(new Pair(roads[i][1], roads[i][2]));
            adj.get(roads[i][1]).add(new Pair(roads[i][0], roads[i][2]));
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Long.compare(a.second, b.second));
        long[] dist = new long[n];
        int[] ways = new int[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0l;
        ways[0] = 1;
        pq.offer(new Pair(0, 0l));
        int mod = (int) 1e9 + 7;
        while(!pq.isEmpty()) {
            Pair p = pq.poll();
            int node = p.first;
            long time = p.second;

            if (time > dist[node]) continue;

            for(Pair pr: adj.get(node)) {
                int adjNode = pr.first;
                long adjTime = pr.second;

                if(time + adjTime < dist[adjNode]) {
                    dist[adjNode] = time + adjTime;
                    pq.offer(new Pair(adjNode, time + adjTime));
                    ways[adjNode] = ways[node];
                } else if(time + adjTime == dist[adjNode]) {
                    ways[adjNode] = (ways[adjNode] + ways[node]) % mod;
                }
            }
        }
        return ways[n-1];
    }
}

class Pair {
    int first;
    //Taken long to prevent overflow
    long second;

    Pair(int f, long s) {
        this.first = f;
        this.second = s;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna