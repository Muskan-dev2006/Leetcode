class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length;
        int n = maze[0].length;


        Queue<int []>q = new LinkedList<>();

        int []dx = {-1,1,0,0};
        int []dy = {0,0,-1,1};

        maze[entrance[0]][entrance[1]] = '+';

        q.add(new int [] {entrance[0], entrance[1]});
        int steps = 0;

        while(!q.isEmpty()){
            int k = q.size();

            for(int i=0; i<k; i++){
                int []pos = q.poll();
                int x = pos[0];
                int y = pos[1];

                if(steps > 0 && (x==0 || y==0 || x==m-1 || y==n-1)){
                    return steps;
                }

                for(int j=0; j<4; j++){
                    int srcx = x + dx[j];
                    int srcy = y + dy[j];


                    if(srcx >=0 && srcy >=0 && srcx < m && srcy < n && maze[srcx][srcy]!='+'){
                        
                        q.add(new int [] {srcx, srcy});
                        maze[srcx][srcy]='+';
                    }
                }
            }
            
            steps++;
        }
        return -1;
    }
}