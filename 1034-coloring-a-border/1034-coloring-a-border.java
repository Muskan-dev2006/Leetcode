class Solution {
    public void dfs(int [][]grid, boolean [][]visited, int m, int n ,int i, int j, int orignalcolor,int color){
        if(i < 0 || j<0 || i >=m || j>=n || visited[i][j] || grid[i][j]!=orignalcolor){
            return;
        }
        visited[i][j] = true;

        dfs(grid,visited,m,n,i+1,j,orignalcolor,color);
        dfs(grid,visited,m,n,i-1,j,orignalcolor,color);
        dfs(grid,visited,m,n,i,j+1,orignalcolor,color);
        dfs(grid,visited,m,n,i,j-1,orignalcolor,color);


    }
    public int[][] colorBorder(int[][] grid, int row, int col, int color) {
        int m = grid.length;
        int n = grid[0].length;
        boolean [][]visited = new boolean[m][n];
        int orignalcolor = grid[row][col];
        dfs(grid,visited,m,n,row,col,orignalcolor,color);



      
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (visited[i][j]) {

                    if (i == 0 || j == 0 ||
                        i == m-1 || j == n-1 ||
                        !visited[i+1][j] ||
                        !visited[i-1][j] ||
                        !visited[i][j+1] ||
                        !visited[i][j-1]) {

                        grid[i][j] = color;
                    }
                }
            }
        }

        return grid;

    }
}