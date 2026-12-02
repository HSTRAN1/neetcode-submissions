/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    private int diameter;

    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null)
            return 0;
        diameter = 0;
        
        findHeight(root);
        return diameter;   
    }
    private int findHeight(TreeNode node) {
        if (node == null)
            return 0;
        int leftHeight = findHeight(node.left);
        int rightHeight = findHeight(node.right);

        diameter = Math.max(leftHeight + rightHeight, diameter);

        return 1 + Math.max(leftHeight,rightHeight);
        
    }
}
