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
    int val = 1;
    public boolean isBalanced(TreeNode root) {
        int value = check(root);
        return val==1;
    }
    public int check(TreeNode root){
        if(root==null) return 0;
        int left = check(root.left);
        int right = check(root.right);
        if(left-right>1) val = 0;
        if(left-right<-1) val = 0;
        return 1+Math.max(left,right);
    }
}
