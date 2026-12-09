class Solution {
    public int minReorder(int n, int[][] connections) {
        ArrayList<ArrayList<int []>>adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

       for(int []edge : connections){
        int u = edge[0];
        int v = edge[1];

        adj.get(u).add(new int[]{v,1});
        adj.get(v).add(new int[]{u,0});
       }

       boolean []visited = new boolean[n];
        return dfs(0, visited, adj);
    }
   public int dfs(int node, boolean[] visited,
                   ArrayList<ArrayList<int[]>> adj) {

        visited[node] = true;

        int count = 0;

        for (int[] edge : adj.get(node)) {

            int neighbour = edge[0];
            int cost = edge[1];

            if (!visited[neighbour]) {

                count += cost;

                count += dfs(neighbour, visited, adj);
            }
        }

        return count;
    }
}