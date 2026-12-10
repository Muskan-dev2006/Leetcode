class Solution {
    int min = Integer.MAX_VALUE;
    public int minScore(int n, int[][] edges) {
        
        ArrayList<ArrayList<int []>>adj = new ArrayList<>();

        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int []edge : edges){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new int []{v,wt});
            adj.get(v).add(new int []{u,wt});
        }

        boolean []visited = new boolean[n+1];

        dfs(1,visited,adj);

        return min;
    }
    public void dfs(int i, boolean []visited, ArrayList<ArrayList<int []>>adj){
        visited[i] = true;
        for(int []edge : adj.get(i)){

            int neighbour = edge[0];
            int wt = edge[1];

            min = Math.min(min,wt);

            if(!visited[neighbour]){
                dfs(neighbour,visited,adj);
            }
        }
    }
}