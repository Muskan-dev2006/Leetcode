class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int [][]dis = new int[m][n];

        boolean [][]vis = new boolean[m][n];
        Queue<int []>q = new LinkedList<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(mat[i][j] == 0){
                    q.add(new int [] {i,j,0});
                    vis[i][j] = true;
                }
                else{
                    vis[i][j] = false;
                }
            }
        }
        int []dx = {-1,1,0,0};
        int []dy = {0,0,-1,1};
        while(!q.isEmpty()){

            int k = q.size();
            for(int i=0; i<k; i++){
                int []pos = q.poll();

                int x = pos[0];
                int y = pos[1];

                int steps = pos[2];
                dis[x][y] = steps;

                for(int j=0; j<4; j++){
                    int srcx = x + dx[j];
                    int srcy = y + dy[j];


                    if(srcx >=0 && srcy >=0 && srcx < m && srcy < n && !vis[srcx][srcy]){
                        vis[srcx][srcy] = true;
                        q.add(new int [] {srcx,srcy,steps+1});
                    }
                }
            }
        }
        return dis;
    }
}