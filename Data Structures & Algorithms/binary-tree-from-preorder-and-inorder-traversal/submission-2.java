class Solution {
    private int preorderIndex = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return helper(preorder, inorder, 0, inorder.length - 1);
    }

    private TreeNode helper(int[] preorder, int[] inorder, int inStart, int inEnd) {
        if (inStart > inEnd) return null;

        // prvi element iz preorder je root
        int rootVal = preorder[preorderIndex++];
        TreeNode root = new TreeNode(rootVal);

        // nađi root u inorder
        int inIndex = -1;
        for (int i = inStart; i <= inEnd; i++) {
            if (inorder[i] == rootVal) {
                inIndex = i;
                break;
            }
        }

        // rekurzivno gradi levo i desno podstablo
        root.left = helper(preorder, inorder, inStart, inIndex - 1);
        root.right = helper(preorder, inorder, inIndex + 1, inEnd);

        return root;
    }
}