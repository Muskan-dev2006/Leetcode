class Solution {
    public long countPairs(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();

        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int []edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        boolean []visited = new boolean[n];

        long ans = 0;
        long remaining = n;

        for(int i=0; i<n; i++){
            if(!visited[i]){
                int size = dfs(i,adj,visited);
                remaining -= size;

                ans += size*remaining;
            }
        }
        return ans;
    }
    public int dfs(int node, ArrayList<ArrayList<Integer>>adj,boolean []visited){
        visited[node] = true;
        int count = 1;

        for(int neighbour: adj.get(node)){

            if(!visited[neighbour]){
                count += dfs(neighbour,adj,visited);
            }
        }

        return count;
    }
}