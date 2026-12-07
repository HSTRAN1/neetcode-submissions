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
    public boolean isBalanced(TreeNode root) {
        return (findDepth(root) != -1);

    }
    private int findDepth(TreeNode node)
    {
        if (node == null)
            return 0;
        else {
            int leftHeight = findDepth(node.left);
            int rightHeight = findDepth(node.right);
            if (leftHeight == -1 || rightHeight == -1)
                return -1;

            int result = 1 + Math.max(leftHeight, rightHeight);

            if (Math.abs(leftHeight - rightHeight) > 1)
                return -1;

            return result;
        }


    }
}
