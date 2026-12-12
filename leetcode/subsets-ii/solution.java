class Solution {
    public void func(int i,int n,int[] nums,List<Integer> list,List<List<Integer>> ans) {
        if(i == n){
            ans.add(new ArrayList<>(list));
            return;
        } 
        list.add(nums[i]);
        func(i+1,n,nums,list,ans);
        list.remove(list.size()-1);
        for(int idx=i+1;idx<n;idx++){
            if(nums[idx]!=nums[i]){
                func(idx,n,nums,list,ans);
                return;
            }
        }
        func(n,n,nums,list,ans);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        func(0,n,nums,new ArrayList<>(),ans);
        return ans;
    }
}