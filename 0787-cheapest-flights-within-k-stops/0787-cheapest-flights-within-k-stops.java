class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int m = flights.length;
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i=0; i<n; i++) {
            adj.add(new ArrayList<Pair>());
        }
        for(int i=0; i<m; i++) {
            adj.get(flights[i][0]).add(new Pair(flights[i][1], flights[i][2]));
        }
        Queue<Tuple> q = new LinkedList<>();
        int[] dist = new int[n];
        Arrays.fill(dist, (int) 1e9);
        dist[src] = 0;
        q.offer(new Tuple(0, src, 0));

        while(!q.isEmpty()) {
            Tuple tp = q.poll();
            int stops = tp.first;
            int node = tp.second;
            int cost = tp.third;

            for(Pair p: adj.get(node)) {
                int adjNode = p.first;
                int nodeCost = p.second;

                if(nodeCost + cost <= dist[adjNode] && stops <= k) {
                    dist[adjNode] = nodeCost + cost;
                    q.offer(new Tuple(stops+1, adjNode, nodeCost + cost));
                }
            }
        }
        return dist[dst] == (int) 1e9 ? -1 : dist[dst];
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

class Tuple {
    int first;
    int second;
    int third;

    Tuple(int f, int s, int t) {
        this.first = f;
        this.second = s;
        this.third = t;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna