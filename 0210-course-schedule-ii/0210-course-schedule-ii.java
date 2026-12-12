class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        

        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();

        for(int i=0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }


        int []ans = new int[numCourses];

        for(int []edge : prerequisites){
            adj.get(edge[1]).add(edge[0]);
        }

        Stack<Integer>st = new Stack<>();

        boolean []visited = new boolean[numCourses];
        boolean []pathvisited = new boolean[numCourses];


        for(int i=0; i<numCourses; i++){
    if(!visited[i]){
        if(dfs(i,visited,pathvisited,adj,st)){
            return new int[0];
        }
    }
}
        int j = 0;
        while(!st.isEmpty()){
            ans[j++] = st.pop();
        }
        return ans;
    }

    public boolean dfs(int node , boolean []visited, boolean []pathvisited,ArrayList<ArrayList<Integer>>adj, Stack<Integer>st){
        visited[node] = true;
        pathvisited[node] = true;

        for(int neigh : adj.get(node)){
            if(!visited[neigh]){
                if(dfs(neigh,visited,pathvisited,adj,st)){
                    return true;
                }
            }
            else if(pathvisited[neigh]){
                return true;
            }
        }
        pathvisited[node] = false;
        st.push(node);

        return false;
    }
}