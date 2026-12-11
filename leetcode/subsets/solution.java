class Solution {
    public void func(int i,int[] nums,List<Integer> list,List<List<Integer>> ans) {
        if(i == nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[i]);
        func(i+1,nums,list,ans);
        list.remove(list.size()-1);
        func(i+1,nums,list,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        func(0,nums,new ArrayList<>(),ans);
        return ans;
    }
}