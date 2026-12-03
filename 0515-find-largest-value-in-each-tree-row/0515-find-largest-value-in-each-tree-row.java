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
    public List<Integer> largestValues(TreeNode root) {
        
        List<Integer> larg = new ArrayList<>();
        if(root == null) return larg;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            int sz= q.size();
            int max = Integer.MIN_VALUE;
            for(int i = 0; i < sz; i++){
                TreeNode front = q.remove();
                if(front.val > max){
                    max = front.val;
                }
                if(front.left != null) q.add(front.left);
                if(front.right != null) q.add(front.right);
            }
            larg.add(max);
        }
        return larg;
    }
}