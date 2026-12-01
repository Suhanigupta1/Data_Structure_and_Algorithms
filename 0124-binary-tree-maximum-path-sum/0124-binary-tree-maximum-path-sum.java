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
    public int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        Sum(root);
        return maxSum;    
    }
    public int Sum(TreeNode root){
        if(root==null){
            return 0;
        }        
        int left = Sum(root.left);
        int right = Sum(root.right);
        maxSum = Math.max(maxSum, left + right + root.val);
        int ans = Math.max(left , right) + root.val;
        if(ans<0){
            return 0;
        }
        return ans;
    }    
}