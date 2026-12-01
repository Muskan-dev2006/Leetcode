class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length;
        int n = maze[0].length;

        Queue<int[]>q = new LinkedList<>();
        q.offer(entrance);
        maze[entrance[0]][entrance[1]] = '+';

        int steps = 0;
        int [][]directions = {{-1,0},{1,0},{0,-1},{0,1}};

        while(!q.isEmpty()){
            int size = q.size();
            for(int k=0; k<size;k++){
                int []cell = q.poll();

                int i = cell[0];
                int j = cell[1];

                if (steps > 0 && (i == 0 || j == 0 || i == m-1 || j == n-1)) {
    return steps;
}

                for(int []dir : directions){
                    int r = i + dir[0];
                    int c = j + dir[1];

                    if(r >=0 && c>= 0 && r <m && c<n && maze[r][c] == '.'){
                        q.offer(new int[]{r,c});
                        maze[r][c] = '+';
                    }
                }
                
            }
             steps++;
           
        }
        return -1;
    }
}