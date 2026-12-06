class Solution {
    public void func(TreeNode root,int maxi,int[] cnt) {
        if(root == null) return;
        if(maxi<=root.val){
            maxi = root.val;
            cnt[0]++;
        }
        func(root.left,maxi,cnt);
        func(root.right,maxi,cnt);
    }
    public int goodNodes(TreeNode root) {
        if(root == null) return 0;
        int[] cnt = new int[1];
        int maxi = Integer.MIN_VALUE;
        func(root,maxi,cnt);
        return cnt[0]; 
    }
}