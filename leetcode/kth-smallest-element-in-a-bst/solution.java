class Solution {
    public int inorder(TreeNode root,int[] k) {
        if(root == null) return -1;
        int val1 = inorder(root.left,k);
        if(val1 != -1 && k[0] == 0) return val1;
        k[0]--;
        if(k[0] == 0) return root.val;
        int val2 = inorder(root.right,k);
        if(val2 != -1 && k[0] == 0) return val2;
        return -1;
    }
    public int kthSmallest(TreeNode root, int k) {
        if(root == null) return 0;
        int[] arr = new int[1];
        arr[0] = k;
        // if(k>list.size()) return -1;
        return inorder(root,arr);
    }
}