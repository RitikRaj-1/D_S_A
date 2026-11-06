class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
        // code here
        int n = adj.size();
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.dist - b.dist);
        ArrayList<Integer> distance = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            distance.add((int) 1e9);
        }

        distance.set(src, 0);
        pq.offer(new Pair(src, 0));
        
        while(!pq.isEmpty()) {
            Pair p = pq.poll();
            int node = p.node;
            int dist = p.dist;
            
            if (dist > distance.get(node)) continue;
            
            for(int i=0; i<adj.get(node).size(); i++) {
                int adjNode = adj.get(node).get(i).get(0);
                int adjWt = adj.get(node).get(i).get(1);
                
                if(adjWt + dist < distance.get(adjNode)) {
                    distance.set(adjNode, adjWt + dist);
                    pq.offer(new Pair(adjNode, adjWt + dist));
                }
            }
        }
        
        return distance;
    }
}

class Pair {
    int node;
    int dist;
    
    Pair(int n, int d) {
        this.node = n;
        this.dist = d;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna