class Solution {
    public int makeConnected(int n, int[][] connections) {
        DisjointSet ds = new DisjointSet(n);
        int cntExtras = 0;
        for(int[] i: connections) {
            int u = i[0];
            int v = i[1];
            if(ds.findparent(u) == ds.findparent(v)) cntExtras++;
            else ds.unionBySize(u, v);
        }
        int cntC = 0;
        for(int i=0; i<n; i++) {
            if(ds.parent.get(i) == i) cntC++;
        }
        int ans = cntC - 1;
        return cntExtras >= ans ? ans : -1;
    }
}

class DisjointSet {
    List<Integer> rank = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();

    DisjointSet(int n) {
        for(int i=0; i<n; i++) {
            rank.add(0);
            parent.add(i);
            size.add(1);
        }
    }

    public int findparent(int node) {
        if(node == parent.get(node)) {
            return node;
        }
        int ultra_parent = findparent(parent.get(node));
        parent.set(node, ultra_parent);
        return parent.get(node);
    }

    public void unionByRank(int u, int v) {
        int ultra_parent_u = findparent(u);
        int ultra_parent_v = findparent(v);
        if(ultra_parent_u == ultra_parent_v) return;
        if(rank.get(ultra_parent_u) < rank.get(ultra_parent_v)) {
            parent.set(ultra_parent_u, ultra_parent_v);
        } else if(rank.get(ultra_parent_u) > rank.get(ultra_parent_v)) {
            parent.set(ultra_parent_v, ultra_parent_u);
        } else {
            parent.set(ultra_parent_v, ultra_parent_u);
            int rank_u_parent = rank.get(ultra_parent_u);
            rank.set(ultra_parent_u, rank_u_parent + 1);
        }
    }

    public void unionBySize(int u, int v) {
        int ultra_parent_u = findparent(u);
        int ultra_parent_v = findparent(v);
        if(ultra_parent_u == ultra_parent_v) return;
        if(size.get(ultra_parent_u) < size.get(ultra_parent_v)) {
            parent.set(ultra_parent_u, ultra_parent_v);
            size.set(ultra_parent_v, size.get(ultra_parent_v) + size.get(ultra_parent_u));
        } else {
            parent.set(ultra_parent_v, ultra_parent_u);
            size.set(ultra_parent_u, size.get(ultra_parent_v) + size.get(ultra_parent_u));
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna