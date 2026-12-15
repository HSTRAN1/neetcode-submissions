class Solution {
    public boolean exist(char[][] board, String word) {
        int index = 0;
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int i = 0; i< board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                    if (findChar(visited, board, word, index, i, j))
                        return true;
                }
            }
        
        return false;
    }
    private boolean findChar(boolean[][] visited, char[][] board, String word, int index, int row, int col) {
        if (index == word.length()) {
            return true;
        }
        if (row < 0 || row >= board.length ||
            col < 0 || col >= board[0].length) { 
                return false;
        }
        if (board[row][col] != word.charAt(index))
            return false;
        
        if (visited[row][col])
            return false;
        
        visited[row][col] = true;

        boolean found = findChar(visited, board, word, index + 1, row + 1, col) ||
        findChar(visited, board, word, index + 1, row - 1, col) ||
        findChar(visited, board, word, index + 1, row, col + 1) ||
        findChar(visited, board, word, index + 1, row, col -1);

        visited[row][col] = false;

        return found;
    }
}
