class Solution {
    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n-1){
            return -1;
        }
        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();
        for(int i=0; i<n;i++){
            adj.add(new ArrayList<>());
        }
        int count = 0;
        for(int []edge : connections){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        boolean []visited = new boolean[n];

        for(int i=0; i<n; i++){
            if(!visited[i]){
                dfs(i,visited,adj);
                count++;
            }
        }

        return count-1;
    }

    public void dfs(int i, boolean []visited,ArrayList<ArrayList<Integer>>adj){
         visited[i] = true;

        for (int neighbour : adj.get(i)) {
            if (!visited[neighbour]) {
                dfs(neighbour,visited,adj);
            }   
        }
    }
}