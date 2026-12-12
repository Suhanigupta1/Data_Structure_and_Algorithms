class Solution {
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        boolean[][] safe = new boolean[n][m];

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(i == 0 || j == 0 || i == n-1 || j == m-1){
                    if(board[i][j]=='O'){
                        connectedRegions(board, i, j, safe);
                    }
                }
            }
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(i!=0 && j!=0 && i!=n-1 && j!=m-1){
                    if(safe[i][j]== false &&  board[i][j]=='O'){
                        board[i][j] ='X';
                    }
                }
            }
        }
    }

    public void connectedRegions( char[][] board, int i, int j, boolean[][] safe){
        if(board[i][j]=='O'){
            safe[i][j] = true;
        }
        int n = board.length;
        int m = board[0].length;

        if(i-1 >= 1 && board[i][j]=='O' && safe[i-1][j]== false  ){
            connectedRegions(board, i-1, j, safe);
        }
        if( j-1 >= 1 && board[i][j]=='O' && safe[i][j-1]== false ){
            connectedRegions(board, i, j-1, safe);
        }
        if(i+1 < n-1 && board[i][j]=='O' && safe[i+1][j]== false){
            connectedRegions(board, i+1, j, safe);
        }
        if( j+1 < m-1 && board[i][j]=='O' && safe[i][j+1]== false ){
            connectedRegions(board, i, j+1, safe);
        }
    }
}