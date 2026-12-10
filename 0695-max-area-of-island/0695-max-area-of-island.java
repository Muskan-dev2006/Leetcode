class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int maxarea = 0;
        boolean [][]visited = new boolean[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1 && !visited[i][j]){
                    int area = dfs(grid,i,j,m,n,visited);
                    maxarea = Math.max(maxarea,area);
                }
            }
        }
        return maxarea;
    }
    public int dfs(int [][]grid, int i, int j, int m, int n,boolean [][]visited){
        

        if( i < 0 || j<0 || i>=m || j>=n || visited[i][j] || grid[i][j]==0){
            return 0;
        }
        int area = 1;
        visited[i][j] = true;

        area += dfs(grid,i+1,j,m,n,visited);
        area += dfs(grid,i-1,j,m,n,visited);
        area += dfs(grid,i,j+1,m,n,visited);
        area += dfs(grid,i,j-1,m,n,visited);

        return area;

    }
}