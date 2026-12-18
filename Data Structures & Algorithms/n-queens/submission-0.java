class Solution {
    public List<List<String>> solveNQueens(int n) {
        int row = 0;
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j< n; j++)
                board[i][j] = '.';

        List<List<String>> result = new ArrayList<>();

        backtrack(n, row, board, result);

        return result;

    }
    private void backtrack(int n, int row, char[][] board, List<List<String>> result) {
        if (row == n) {
            List<String> solution = new ArrayList<>();
            for (char[] r : board)
                solution.add(new String(r));
            result.add(solution);
            return;
        }
        for (int col = 0; col < n; col++) { 
            if (!isSafe(board, row, col))
                continue;
            board[row][col] = 'Q';

            backtrack(n,row + 1, board, result);

            board[row][col] = '.';    
        }
    }
    private boolean isSafe(char[][] board, int row, int col) {
        if (row == 0)
            return true;
        for (int r = row - 1; r >= 0; r--)
            if (board[r][col] == 'Q')
                return false;
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--)
            if (board[r][c] == 'Q')
                return false;
        for (int r = row - 1, c = col + 1; r >= 0 && c < board.length; r--, c++)
            if (board[r][c] == 'Q')
                return false;
        return true;
    }

}
