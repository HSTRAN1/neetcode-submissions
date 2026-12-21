class PrefixTree {
    private TrieNode root;

    public PrefixTree() {
        root = new TrieNode();
    }

    public void insert(String word) {
        char[] arr = word.toCharArray();
        TrieNode current = root;
        for (char ch : arr){
            int index = ch - 'a';
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();     
            }
            current = current.children[index];          
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word) {

        TrieNode node = findNode(word);
        if (node == null)
            return false;
        return node.isEndOfWord;

    }

    public boolean startsWith(String prefix) {
        TrieNode node = findNode(prefix);
        return (node != null);

    }
    private TrieNode findNode(String word) {
        char[] arr = word.toCharArray();
        TrieNode current = root;

        for (char ch: arr) {
            int index = ch - 'a';
            if (current.children[index] == null)
                return null;
            current = current.children[index];
        }
        return current;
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
