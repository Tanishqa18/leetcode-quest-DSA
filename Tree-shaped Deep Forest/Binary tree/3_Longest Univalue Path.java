
class Solution {
    int ans = 0;

    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return ans;
    }

    public int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = dfs(root.left);
        int right = dfs(root.right);

        int l = 0;
        int r = 0;

        if (root.left != null && root.left.val == root.val) {
            l = left + 1;
        }

        if (root.right != null && root.right.val == root.val) {
            r = right + 1;
        }

        ans = Math.max(ans, l + r);

        return Math.max(l, r);
    }
}
