class Solution {
    public void solveSudoku(char[][] board) {
        backtrack(board);
    }

    public boolean backtrack(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        for(int row=0; row<n; row++){
            for(int col=0; col<m; col++){
                if(board[row][col] == '.'){
                    for(char ch = '1'; ch <= '9'; ch++) {
                        if (isSafe(board, row, col, ch)){
                            board[row][col] = ch;  // Choose
                            if (backtrack(board)) {
                                return true;      // Explore
                            }
                            board[row][col] = '.'; // Undo
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isSafe(char[][] board, int row,
                          int col, char ch) {
        int n = board.length;
        int m = board[0].length;

        for(int j = 0; j < m; j++){
            if(board[row][j] == ch){
                return false;
            }
        }
        for(int i = 0; i < n; i++){
            if(board[i][col] == ch){
                return false;
            }
        }
        int r = (row / 3) * 3; 
        int c = (col / 3) * 3;
        
        for(int i=r; i<r+3; i++){
            for(int j=c; j<c+3; j++){
                if(board[i][j] == ch){
                    return false;
                }
            }
        };

        return true;
    }
}