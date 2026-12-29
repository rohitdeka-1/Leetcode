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

    public boolean isIdentical(TreeNode p, TreeNode q) {

        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) {
            return false;
        }

        boolean leftSide = isIdentical(p.left, q.left);
        boolean rightSide = isIdentical(p.right, q.right);

        return (leftSide && rightSide);

    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if (root == null) {
            return false;
        }

        if ((root.val == subRoot.val) && isIdentical(root, subRoot)) {
            return true;
        }

        boolean leftSide = isSubtree(root.left, subRoot);
        boolean rightSide = isSubtree(root.right, subRoot);

        return leftSide || rightSide;

    }
}