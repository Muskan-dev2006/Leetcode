class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;

        int orignalColor = image[sr][sc];
        if(orignalColor == color){
            return image;
        }

        Queue<int []>q = new LinkedList<>();
        image[sr][sc] = color; 
        q.add(new int []{sr,sc});

        int []dx = {-1,1,0,0};
        int []dy = {0,0,-1,1};
        while(!q.isEmpty()){
            
            int []ans = q.poll();
            int x = ans[0];
            int y = ans[1];

            for(int i=0; i<4; i++){
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(nx < 0 || nx >= m || ny < 0 || ny >=n){
                    continue;
                }
                 if(image[nx][ny]!= orignalColor){
                    continue;
                }


                image[nx][ny] = color;

                q.add(new int[]{nx,ny});
            }
        }

        return image;
    }
}