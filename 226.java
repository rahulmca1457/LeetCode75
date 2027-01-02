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
    public TreeNode invertTree(TreeNode root) {
        check(root);
        return root;
    }
    public void check(TreeNode root){
        if(root==null) return;
        check(root.left);
        check(root.right);
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
    }
}
