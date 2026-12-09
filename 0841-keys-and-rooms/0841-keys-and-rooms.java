class Solution {
    public void dfs(int i, List<List<Integer>>rooms, boolean []visited){
        visited[i] = true;
        for(int num : rooms.get(i)){
            if(!visited[num]){
                dfs(num,rooms,visited);
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean []visited = new boolean[n];

        dfs(0,rooms,visited);

        for(int i=0; i<n; i++){
            if(!visited[i]){
                return false;
            }
        }

        return true;
    }
}