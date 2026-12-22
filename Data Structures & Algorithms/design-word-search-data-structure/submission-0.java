class WordDictionary {

    private TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode current = root;
        char[] arr = word.toCharArray();

        for (char ch : arr) {
            int index = ch - 'a';
            if (current.children[index] == null)
                current.children[index] = new TrieNode(); 
            current = current.children[index];
        }
        current.isEndOfWord = true; 
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int i, TrieNode current) {
        //base case
        if (i == word.length())
            return current.isEndOfWord;
        //case 1: wildcard character
        if (word.charAt(i) == '.') {
            for (TrieNode child : current.children) {
                if (child != null && dfs(word, i+1, child))
                    return true;
            }
            return false;
        }
        //case 2: regular character
        else {
            int index = word.charAt(i) - 'a';
            if (current.children[index] == null)
                return false;
            return dfs(word, i+1, current.children[index]);
        }
    }

    class TrieNode {
        TrieNode[] children;
        boolean isEndOfWord;

        public TrieNode() {
            children = new TrieNode[26];
            isEndOfWord = false;
        }
    }

  
}
