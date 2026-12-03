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
    public int func(TreeNode root,int[] maxi) {
        if(root == null) return 0;
        int lh = func(root.left,maxi);
        int rh = func(root.right,maxi);
        maxi[0] = Math.max(maxi[0],lh + rh);
        return 1 + Math.max(lh,rh);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        int[] maxi = new int[1];
        func(root,maxi);
        return maxi[0];
    }
}