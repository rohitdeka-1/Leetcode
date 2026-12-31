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
    int count;
    public void solve(TreeNode root, int curr){
        if(root == null){
            return;
        }

        if(root.val>=curr){
            count++;
        }
        curr = Math.max(curr, root.val);

        solve(root.left,curr);
        solve(root.right,curr);

    }
    
    public int goodNodes(TreeNode root) {
        solve(root,Integer.MIN_VALUE);
        return count;
    }
}