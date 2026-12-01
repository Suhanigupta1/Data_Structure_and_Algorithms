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
    public int ans = -1 ;
    public int count = 0;
    public int kthSmallest(TreeNode root, int k) {
        bstPreOrderTraversal(root, k);
        return ans;
    }
    public void bstPreOrderTraversal(TreeNode root,  int k){
        if(root==null){
            return;
        }
        bstPreOrderTraversal(root.left, k);
        count++;
        if(count==k){
            ans = root.val;
            return;
        }
        bstPreOrderTraversal(root.right, k);
    }
}