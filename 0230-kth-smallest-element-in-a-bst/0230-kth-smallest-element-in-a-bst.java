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
    public List<Integer> arr;
    public int kthSmallest(TreeNode root, int k) {
        arr = new ArrayList<Integer>();
        bstPreOrderTraversal(root);
        int n = arr.size();
        if( k-1>=n){
            return -1;
        }
        return arr.get(k-1);
    }
    public void bstPreOrderTraversal(TreeNode root){
        if(root==null){
            return;
        }
        bstPreOrderTraversal(root.left);
        arr.add(root.val);
        bstPreOrderTraversal(root.right);
    }
}