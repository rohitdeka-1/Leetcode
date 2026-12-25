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

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> res = new ArrayList<>();
        if(root==null){
            return res;
        }

        q.offer(root);
        boolean left = true;

        while(!q.isEmpty()){
            int len = q.size();
            LinkedList<Integer> curr = new LinkedList<>();
            
            for(int i=0;i<len;i++){
                TreeNode front = q.poll();
                if(left){
                    curr.addLast(front.val);
                } else{
                    curr.addFirst(front.val);
                }

                if(front.left!=null) q.offer(front.left);
                if(front.right!=null) q.offer(front.right);

            }

            res.add(curr);
            left = !left;

        }
        return res;
    }

}