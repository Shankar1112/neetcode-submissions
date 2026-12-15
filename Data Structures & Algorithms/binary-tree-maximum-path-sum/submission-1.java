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
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        pathSum(root);
        return this.max;
    }

    int pathSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = pathSum(root.left);
        int right = pathSum(root.right);
        int curr = root.val;
        if (left > 0) {
            curr += left;
        } else {
            left = 0;
        }
        if (right > 0) {
            curr += right;
        } else {
            right = 0;
        }
        this.max = Math.max(curr, max);
        return Math.max(root.val + left, root.val + right);
    }
}
