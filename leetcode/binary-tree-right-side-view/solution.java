class Solution {
    public void func(int i,TreeNode root,List<Integer> ans) {
        if(root == null) return;
        if(ans.size() == i) ans.add(root.val);
        func(i+1,root.right,ans);
        func(i+1,root.left,ans);
    }
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        func(0,root,ans);
        return ans;
    }
}