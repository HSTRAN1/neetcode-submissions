class Solution {
    private TrieNode root;
    public List<String> findWords(char[][] board, String[] words) {
        root = new TrieNode();
        //insert the word into the trie
        for (String word : words)
        {
            addWord(word);
        }
        //dfs from every cell
        List<String> result = new ArrayList<>();
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(visited,board,i,j,root,result);
            }
        }
        return result;
    }
    private void dfs(boolean[][] visited, char[][] board, int i, int j, 
                        TrieNode current, List<String> result) {
        //base case
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length)
            return;
        if (visited[i][j])
            return;
        int index = board[i][j] - 'a';
        if (current.children[index] == null)
            return;
        //move to the corresponding trie child
        current = current.children[index];
        //check if a complete word is found
        if (current.word != null) {
            result.add(current.word);
            current.word = null;
        }  
        //mark cell as visited
        visited[i][j] = true;
        //explore 4 directions
        dfs(visited, board, i + 1, j, current, result);
        dfs(visited, board, i, j + 1, current, result);
        dfs(visited, board, i - 1, j, current, result);
        dfs(visited, board, i, j -1, current, result);

        //restore cell
        visited[i][j] = false;
    }

    private void addWord(String word) {
        TrieNode current = root;
        char[] arr = word.toCharArray();

        for (char ch : arr) {
            int index = ch - 'a';

            if (current.children[index] == null)
                current.children[index] = new TrieNode();
            current = current.children[index];
        }
        current.word = word;
    }
    class TrieNode {
        TrieNode[] children;
        String word;

        public TrieNode() {
            children = new TrieNode[26];
        }
    }
}
