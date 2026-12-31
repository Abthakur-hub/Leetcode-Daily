class Solution {
    int max;

    public int diameterOfBinaryTree(TreeNode root) {
        max = 0;
        levels(root);
        return max;
    }

    public int levels(TreeNode root) {
        if(root == null) return 0;

        int a = levels(root.left);
        int b = levels(root.right);

        max = Math.max(max, a + b);

        return 1 + Math.max(a, b);
    }
}