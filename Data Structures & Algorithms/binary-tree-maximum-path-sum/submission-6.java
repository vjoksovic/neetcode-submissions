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
    
    private static int res = 0;

    public static int maxPathSum(TreeNode root) {
        res = Integer.MIN_VALUE;
        dfs(root);
        return res;
    }

    private static int[] dfs(TreeNode node) { //first split, second no split
        if (node == null)
           return new int[]{0, 0};
        int[] left = dfs(node.left);
        int[] right = dfs(node.right);
        int noSplit = Math.max(Math.max(left[1], right[1]), 0) + node.val;
        int split = Math.max(noSplit, left[1] + right[1] + node.val);
        res = Math.max(res, split);
        return new int[]{split, noSplit};
    }
}
