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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> avg = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int sz = q.size();
            long sum = 0;
            for(int i = 0; i < sz; i++){
                TreeNode front = q.remove();
                sum += front.val;
                
                if(front.left != null) q.add(front.left);
                if(front.right != null) q.add(front.right);
                
            }
            double average =  (double)sum / sz;
            avg.add(average);
        }
        return avg;
        
    }
}