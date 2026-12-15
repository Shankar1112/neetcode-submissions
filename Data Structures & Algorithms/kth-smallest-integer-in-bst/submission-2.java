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
    int res, remaining; 
    public int kthSmallest(TreeNode root, int k) {
        remaining = k;
        inorder(root);
        return this.res;
    }

    void inorder(TreeNode root) {
        if (root == null) {
            return;
        }
        inorder(root.left);

        if (--remaining == 0) {
            this.res = root.val;
            return;
        }
        inorder(root.right);
    }
}
