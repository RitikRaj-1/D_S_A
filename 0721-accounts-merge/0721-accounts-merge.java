class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DisjointSet ds = new DisjointSet(n);
        HashMap<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String mail = accounts.get(i).get(j);
                if (!map.containsKey(mail)) {
                    map.put(mail, i);
                } else {
                    ds.unionBySize(i, map.get(mail));
                }
            }
        }
        ArrayList<String>[] mergedMail = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            mergedMail[i] = new ArrayList<>();
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String mail = entry.getKey();
            int node = ds.findparent(entry.getValue());
            mergedMail[node].add(mail);
        }

        List<List<String>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (mergedMail[i].size() == 0)
                continue;
            ArrayList<String> ls = mergedMail[i];
            Collections.sort(ls);
            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            for (String s : ls) {
                temp.add(s);
            }
            ans.add(temp);
        }
        return ans;
    }
}

class DisjointSet {
    List<Integer> rank = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();

    DisjointSet(int n) {
        for (int i = 0; i < n; i++) {
            rank.add(0);
            parent.add(i);
            size.add(1);
        }
    }

    public int findparent(int node) {
        if (node == parent.get(node)) {
            return node;
        }
        int ultra_parent = findparent(parent.get(node));
        parent.set(node, ultra_parent);
        return parent.get(node);
    }

    public void unionByRank(int u, int v) {
        int ultra_parent_u = findparent(u);
        int ultra_parent_v = findparent(v);
        if (ultra_parent_u == ultra_parent_v)
            return;
        if (rank.get(ultra_parent_u) < rank.get(ultra_parent_v)) {
            parent.set(ultra_parent_u, ultra_parent_v);
        } else if (rank.get(ultra_parent_u) > rank.get(ultra_parent_v)) {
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
        if (ultra_parent_u == ultra_parent_v)
            return;
        if (size.get(ultra_parent_u) < size.get(ultra_parent_v)) {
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