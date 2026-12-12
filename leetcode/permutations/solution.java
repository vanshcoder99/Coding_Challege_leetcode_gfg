class Solution {
    public void func(int[] nums,LinkedHashSet<Integer> st,List<List<Integer>> ans) {
        if(st.size() == nums.length){
            ans.add(new ArrayList<>(st));
            return;
        }
        for(int i=0;i<nums.length;i++){
            int val = nums[i];
            if(!st.contains(val)){
                st.add(val);
                func(nums,st,ans);
                st.remove(nums[i]);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        func(nums,new LinkedHashSet<>(),ans);
        return ans;
    }
}