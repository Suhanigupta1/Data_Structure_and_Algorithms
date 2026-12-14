class Solution {
    boolean[][] visited;

    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        visited = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (dfs(board, word, i, j, 0, n, m)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public boolean dfs(char[][] board, String word,
                       int row, int col, int index,
                       int n, int m) {

        // Successfully matched the entire word
        if (index == word.length()) {
            return true;
        }

        // Invalid cell
        if (row < 0 || row >= n ||
            col < 0 || col >= m ||
            visited[row][col] ||
            board[row][col] != word.charAt(index)) {
            return false;
        }

        // Choose
        visited[row][col] = true;

        // Explore
        boolean found =
            dfs(board, word, row, col-1, index+1, n, m) ||
            dfs(board, word, row, col+1, index+1, n, m) ||
            dfs(board, word, row-1, col, index+1, n, m) ||
            dfs(board, word, row+1, col, index+1, n, m);

        // Backtrack
        visited[row][col] = false;

        return found;
    }
}