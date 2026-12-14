class Solution {
    public List<List<String>> ans;

    public List<List<String>> solveNQueens(int n) {
        ans = new ArrayList<>();
        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        backtrack(board, 0, n);
        return ans;
    }

    public void backtrack(char[][] board, int row, int n) {

        // Base case
        if (row == n) {
            List<String> ls = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                ls.add(new String(board[i]));
            }

            ans.add(ls);
            return;
        }

        for (int col = 0; col < n; col++) {

            if (isSafe(board, row, col, n)) {

                // Choose
                board[row][col] = 'Q';

                // Explore
                backtrack(board, row + 1, n);

                // Undo
                board[row][col] = '.';
            }
        }
    }

    public boolean isSafe(char[][] board, int row,
                          int col, int n) {

        // Check vertically upward
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Check upper-left diagonal
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0; i--, j--) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // Check upper-right diagonal
        for (int i = row - 1, j = col + 1;
             i >= 0 && j < n; i--, j++) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }
}