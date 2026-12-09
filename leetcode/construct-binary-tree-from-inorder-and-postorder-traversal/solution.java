class Solution {
    public TreeNode construct(int[] postorder,int postst,int postend,int[] inorder,int inst,int inend,Map<Integer,Integer> mpp) {
        if(postst>postend || inst>inend) return null;
        TreeNode root = new TreeNode(postorder[postend]);
        int inroot = mpp.get(root.val);
        int n = inorder.length;
        int numsleft = inroot - inst;
        root.left = construct(postorder,postst,postst+numsleft-1,inorder,inst,inroot-1,mpp);
        root.right = construct(postorder,postst+numsleft,postend-1,inorder,inroot+1,inend,mpp);
        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length;
        Map<Integer,Integer> mpp = new HashMap<>();
        for(int i=0;i<n;i++) mpp.put(inorder[i],i);
        TreeNode root = construct(postorder,0,n-1,inorder,0,n-1,mpp);
        return root;
    }
}