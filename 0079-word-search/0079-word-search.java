class Solution {
    public boolean search(char [][]board, String word, int i, int j, boolean [][]visited, int index){
        if(index == word.length()){
            return true;
        }
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || visited[i][j] || word.charAt(index) != board[i][j]){
            return false;
        }
        visited[i][j] = true;

        boolean found = search(board,word,i+1,j,visited,index+1) || search(board,word,i-1,j,visited,index+1) || search(board,word,i,j+1,visited,index+1) || search(board,word,i,j-1,visited,index+1);

        visited[i][j] = false;

        return found;


    }
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        boolean [][]visited = new boolean[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(search(board,word,i,j,visited,0)){
                    return true;
                }
            }
        }
        return false;
    }
}