/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        
        Map<Node, Node> visited = new HashMap<>();
        Node root = dfs(visited, node);

        return root;
    }
    private Node dfs(Map<Node,Node> visited, Node node) {
        if (node == null)
            return null;
        //if already visited, return its existing clone
        if (visited.containsKey(node))
            return visited.get(node);

        //create the clone and put it in hashmap
        Node clone = new Node(node.val);
        visited.put(node,clone);
        
        //loop through neighbor and recursively clone them
        for (Node neighbor: node.neighbors) {
            clone.neighbors.add(dfs(visited, neighbor));
        }

        return clone;

    }
}