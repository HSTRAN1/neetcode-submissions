class Solution {
    public List<List<String>> solveNQueens(int n) {
        int row = 0;
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j< n; j++)
                board[i][j] = '.';

        List<List<String>> result = new ArrayList<>();

        boolean[] columns = new boolean[n];
        boolean[] diaganol1 = new boolean[2*n - 1];
        boolean[] diaganol2 = new boolean[2*n - 1];

        backtrack(n, row, board, result, columns, diaganol1, diaganol2);

        return result;

    }
    private void backtrack(int n, int row, char[][] board, List<List<String>> result,
                            boolean[] columns,  boolean[] diaganol1, boolean[] diaganol2 ) {
        if (row == n) {
            List<String> solution = new ArrayList<>();
            for (char[] r : board)
                solution.add(new String(r));
            result.add(solution);
            return;
        }
        for (int col = 0; col < n; col++) { 
            int d1 = row - col + n - 1;
            int d2 = row + col;
            if (columns[col] || diaganol1[d1] || diaganol2[d2])
                continue;
            board[row][col] = 'Q';
            columns[col] = true;
            diaganol1[d1] = true;
            diaganol2[d2] = true;

            backtrack(n,row + 1, board, result, columns, diaganol1, diaganol2);

            board[row][col] = '.';
            columns[col] = false;
            diaganol1[d1] = false;
            diaganol2[d2] = false;    
        }
    }
  
}
