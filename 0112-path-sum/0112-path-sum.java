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

    public boolean solve(TreeNode root, int sum, int targetSum){
        
        if(root==null){
            return false;
        }

        sum = sum + root.val;

        if(root.left == null && root.right==null){
            if(sum==targetSum){
                return true;
            }
        } 

        boolean leftSide = solve(root.left,sum , targetSum );
        boolean rightSide = solve(root.right,sum , targetSum );

        return leftSide || rightSide;
    }
    
    public boolean hasPathSum(TreeNode root, int targetSum) {
        
        return  solve(root, 0, targetSum);

    }
}