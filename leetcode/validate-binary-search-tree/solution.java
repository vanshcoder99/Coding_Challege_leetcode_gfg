class Solution {
    public boolean func(TreeNode root,long mini,long maxi){
        if(root == null) return true;
        if(root.val >= maxi || root.val<=mini) return false;
        return func(root.left,mini,root.val) && func(root.right,root.val,maxi);
    }
    public boolean isValidBST(TreeNode root) {
        return func(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
}