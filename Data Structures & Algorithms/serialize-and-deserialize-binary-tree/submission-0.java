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

public class Codec {

    private String delimiter = "|";

    public String serialize(TreeNode root) {
        StringBuilder res = new StringBuilder();
        serialize(root, res);
        return res.toString();
    }

    private void serialize(TreeNode root, StringBuilder res) {
        if (root == null) {
            res.append("N").append(delimiter);
            return;};
        res.append(root.val).append(delimiter);
        serialize(root.left, res);
        serialize(root.right, res);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] vals = data.split("\\|");
        int[] index = new int[]{0};
        TreeNode root = new TreeNode(0);
        TreeNode res = deserialize(vals, index, root);
        return res;
    }

    private TreeNode deserialize(String[] data, int[] i, TreeNode root) {
        if (i[0] >= data.length) return null;
        if (data[i[0]].equals("N")) {
            i[0]++;
            return null;
        }
        root=new TreeNode(Integer.parseInt(data[i[0]++]));
        root.left=deserialize(data, i, root);
        root.right=deserialize(data, i, root);
        return root;
    }
}
