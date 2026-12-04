class Solution {
    public void func(TreeNode root,List<String> ans,List<Integer> list) {
        if(root == null) return;
        list.add(root.val);
        if(root.left == null && root.right == null){
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<list.size();i++){
                sb.append(list.get(i));
                if(i != list.size()-1) sb.append("->");
            }
            ans.add(sb.toString());
        }
        func(root.left,ans,list);
        func(root.right,ans,list);
        list.remove(list.size()-1);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        if(root == null) return ans;
        func(root,ans,new ArrayList<>());
        return ans;
    }
}