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
    List<String> ans = new ArrayList<>();

    public void solve(TreeNode root,String name){

        if(root==null){
            return;
        }

        name = name + root.val;

        if(root.left == null && root.right==null ){
            ans.add(name);
        }

        solve(root.left,name+"->");
        solve(root.right,name+"->");

    }

    public List<String> binaryTreePaths(TreeNode root) {
        solve(root,"");
        return ans;
    }
}