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
    //here the max is sent by its root from the top only, so when the left completes and moves to the right,
    //it will send 3 as max for 4.
    public int goodNodes(TreeNode root) {
        return check(root,root.val);
    }
    public int check(TreeNode root,int max){
        if(root==null) return 0;
        int count = 0;
        if(root.val>=max){
            count = 1;
            max = root.val;
        }
        count+=check(root.left,max);
        count+=check(root.right,max);
        return count;
    }
}












