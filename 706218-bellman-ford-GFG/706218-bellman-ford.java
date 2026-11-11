class Solution {
	public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {
		// code here
		ArrayList<Integer> dist = new ArrayList<>(Collections.nCopies(V, (int) 1e8));
		dist.set(src, 0);
		for (int i = 0; i<V; i++) {
			for (int[] it: edges) {
				int u = it[0];
				int v = it[1];
				int wt = it[2];
				
				if (dist.get(u) != (int) 1e8 && dist.get(u) + wt < dist.get(v)) {
					dist.set(v, dist.get(u) + wt);
				}
			}
		}
		
		for (int[] it: edges) {
			int u = it[0];
			int v = it[1];
			int wt = it[2];
			
			if (dist.get(u) != (int) 1e8 && dist.get(u) + wt < dist.get(v)) {
				ArrayList<Integer> temp = new ArrayList<>(List.of(-1));
				return temp;
			}
		}
		
		return dist;
	}
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna