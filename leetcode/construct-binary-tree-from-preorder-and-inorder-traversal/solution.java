class Solution {
    public TreeNode construct(int prest,int prend,int[] preorder,int inst,int inend,int[] inorder,Map<Integer,Integer> mpp) {
        if(prest>prend || inst>inend) return null;
        TreeNode root = new TreeNode(preorder[prest]);
        int inroot = mpp.get(root.val);
        int numsleft = inroot - inst;
        root.left = construct(prest+1,prest+numsleft,preorder,inst,inroot-1,inorder,mpp);
        root.right = construct(prest+numsleft+1,prend,preorder,inroot+1,inend,inorder,mpp);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        Map<Integer,Integer> mpp = new HashMap<>();
        for(int i=0;i<n;i++){
            mpp.put(inorder[i],i);
        }
        TreeNode root = construct(0,n-1,preorder,0,n-1,inorder,mpp);
        return root; 
    }
}