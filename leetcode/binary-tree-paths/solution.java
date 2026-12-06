class Solution {
    public void func(TreeNode root,List<Integer> list,List<String> ans) {
        if(root == null) return;
        list.add(root.val);
        if(root.left == null && root.right == null){
            int n = list.size();
            StringBuilder sb = new StringBuilder(); 
            for(int i=0;i<n;i++){
                sb.append(list.get(i));
                if(i != n-1) sb.append("->");
            }
            ans.add(sb.toString());
        }
        func(root.left,list,ans);
        func(root.right,list,ans);
        list.remove(list.size()-1);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        func(root,new ArrayList<>(),ans);
        return ans;
    }
}