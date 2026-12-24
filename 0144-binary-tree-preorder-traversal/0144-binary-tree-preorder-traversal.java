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

    ArrayList<Integer> arr = new ArrayList<>();

    public void solve(TreeNode root){

        if(root == null) return;
        
        arr.add(root.val);
        solve(root.left);
        solve(root.right);
    }

    public List<Integer> preorderTraversal(TreeNode root) {
        solve(root);
        return arr;
    }
}