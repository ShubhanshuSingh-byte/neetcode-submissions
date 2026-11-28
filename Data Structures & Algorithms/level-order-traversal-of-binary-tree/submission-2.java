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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if(root==null) return list;


        Queue<TreeNode> r = new LinkedList<>();
        r.offer(root);
        
        while(!r.isEmpty()){
            int size=r.size();
            List<Integer> level = new ArrayList<>();
            for(int i=0; i<size; i++){
                TreeNode curr = r.poll();
                level.add(curr.val);
                if(curr.left!=null){
                    r.offer(curr.left);
                }
                if(curr.right!=null){
                    r.offer(curr.right);
                }
                
            }
            list.add(level);
        }
        return list;
    }
}
