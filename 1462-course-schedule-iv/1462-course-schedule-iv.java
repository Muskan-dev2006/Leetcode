class Solution {
    public List<Boolean> checkIfPrerequisite(
            int numCourses, int[][] prerequisites, int[][] queries) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i=0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : prerequisites){
            adj.get(edge[0]).add(edge[1]);
        }

        List<Boolean> ans = new ArrayList<>();

        for(int[] query : queries){
            boolean[] visited = new boolean[numCourses];

            ans.add(dfs(query[0], query[1], visited, adj));
        }

        return ans;
    }

    public boolean dfs(int node, int target,
                       boolean[] visited,
                       ArrayList<ArrayList<Integer>> adj){

        if(node == target){
            return true;
        }

        visited[node] = true;

        for(int neigh : adj.get(node)){
            if(!visited[neigh]){
                if(dfs(neigh, target, visited, adj)){
                    return true;
                }
            }
        }

        return false;
    }
}