class Solution {
    public TreeNode func(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return root;
        int val1 = root.val,val2 = p.val,val3 = q.val;
        TreeNode ans = null;
        if(val1>val2 && val1>val3) ans = func(root.left,p,q);
        else if(val1<val2 && val1<val3) ans = func(root.right,p,q);
        else ans = root;
        return ans;
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || p == null || q == null) return root;
        return func(root,p,q);
    }
}