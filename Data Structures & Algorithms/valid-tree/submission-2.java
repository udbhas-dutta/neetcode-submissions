class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length > n-1) return false;

        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i<edges.length; i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }

        Set<Integer> set = new HashSet<>();

        
        if(!helper(adj, set, -1, 0)) return false;
        
        return set.size() == n;
    }
    public boolean helper(List<List<Integer>> adj, Set<Integer> set, int parent, int curr){
        if(set.contains(curr)) return false;

        set.add(curr);
        List<Integer> list = adj.get(curr);
        for(int i : list){
            if(i == parent) continue;
            if(!helper(adj, set, curr, i)) return false;
        }
        return true;
    }
}
