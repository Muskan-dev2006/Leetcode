class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        if(grid[0][0] == 1 || grid[m-1][n-1] == 1){
            return -1;
        }

        boolean[][] visited = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{0,0});
        visited[0][0] = true;

        // Correction 1: Eight directions
        int[] dx = {-1,1,0,0,-1,-1,1,1};
        int[] dy = {0,0,-1,1,-1,1,-1,1};

        int steps = 1;

        while(!q.isEmpty()){
            int size = q.size();

            for(int i=0; i<size; i++){
                int[] pos = q.poll();
                int x = pos[0];
                int y = pos[1];

                if(x == m-1 && y == n-1){
                    return steps;
                }

                // Correction 2
                for(int k=0; k<8; k++){
                    int srcx = x + dx[k];
                    int srcy = y + dy[k];

                    if(srcx >= 0 && srcy >= 0 &&
                       srcx < m && srcy < n &&
                       !visited[srcx][srcy] &&
                       grid[srcx][srcy] == 0){

                        q.add(new int[]{srcx, srcy});
                        visited[srcx][srcy] = true;
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}