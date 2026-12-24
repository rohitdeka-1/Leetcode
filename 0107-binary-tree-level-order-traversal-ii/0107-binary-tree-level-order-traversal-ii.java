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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return ans;
        q.offer(root);
        while(!q.isEmpty()){
            int len = q.size();
            ArrayList<Integer> curr = new ArrayList<>();
            for(int i=0;i<len;i++){
                TreeNode front = q.poll();
                curr.add(front.val);

                if(front.left!=null){
                    q.offer(front.left);
                }

                if(front.right!=null){
                    q.offer(front.right);
                }

            }
            ans.addFirst(curr);
        }

        return ans;

    }
}