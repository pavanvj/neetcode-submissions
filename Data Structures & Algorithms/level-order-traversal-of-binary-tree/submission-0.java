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
       List<List<Integer>> res = new ArrayList<>();
       Queue<TreeNode> q = new LinkedList<>();
       q.add(root);
       while(!q.isEmpty()){
         System.out.println("Here");
        int size = q.size();
         List<Integer> res1 = new ArrayList<>();
        for(int i=0;i<size;i++){
            TreeNode node = q.poll();
         if(node!=null){
           res1.add(node.val);
             q.add(node.left);
             q.add(node.right); 
         }
        }
        if(res1.size()>0)
        res.add(res1);
       } 
       return res;
    }
}
