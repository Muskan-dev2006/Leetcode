class Solution {
    public boolean dfs(int node, int col, ArrayList<ArrayList<Integer>>adj, int []color){
        color[node] = col;

        for(int neighbour : adj.get(node)){
            if(color[neighbour] == -1){
                if(!dfs(neighbour, 1-col,adj,color)){
                    return false;
                }
            }
            else if(color[neighbour]== color[node]){
                    return false;
            }
        }
        return true;
    }
    public boolean possibleBipartition(int n, int[][] dislikes) {
        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();

        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }

        for(int []edge : dislikes){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);

        }


        int []color = new int[n+1];

        Arrays.fill(color,-1);

        for(int i=1; i<=n; i++){
            if(color[i] == -1){
                if(!dfs(i,0,adj,color)){
                    return false;
                }
            }
        }

        return true;
    }
}