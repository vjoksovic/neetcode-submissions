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
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        dfs(root, list, k);
        return list.get(k-1);
    }


    private void dfs(TreeNode root, ArrayList<Integer> arr, int k) {
        if (root == null) return;
        dfs(root.left, arr, k);
        arr.add(root.val);
        k--;
        if (k==0)
            return;
        dfs(root.right, arr, k);
    }
}
