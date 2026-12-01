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
    List<Integer> arr;
    public boolean findTarget(TreeNode root, int k) {
        arr = new ArrayList<Integer>();
        bstPreOrderTraversal(root);
        int i = 0;
        int j = arr.size()-1;
        while(i<j){
            int sum = arr.get(i)+arr.get(j);
            if(sum == k){
                return true;
            }else if(sum < k){
                i++;
            }else{
                j--;
            }
        }   
        return false;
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