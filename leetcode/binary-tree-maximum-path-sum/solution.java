class Solution {
    public int func(TreeNode root,int[] maxi) {
        if(root == null) return 0;
        int lh = Math.max(0,func(root.left,maxi));
        int rh = Math.max(0,func(root.right,maxi));
        maxi[0] = Math.max(maxi[0],root.val + lh + rh);
        return root.val + Math.max(lh,rh);
    }
    public int maxPathSum(TreeNode root) {
        if(root == null) return 0;
        int[] maxi = new int[1];
        maxi[0] = Integer.MIN_VALUE;
        func(root,maxi);
        return maxi[0];
    }
}