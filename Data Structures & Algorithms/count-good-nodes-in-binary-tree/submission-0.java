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
   
      int res =0;

    public int goodNodes(TreeNode root) {
        dfs(root, root);
        return res;
    }

    public void dfs(TreeNode node, TreeNode previous) {
        if (node == null) {
            return;
        }
        if (previous.val <= node.val)
            res+=1;
        TreeNode max;
        if (previous.val>node.val)
            max=previous;
        else
            max=node;
        dfs(node.left, max);
        dfs(node.right, max);

    }   
}
