class Solution {
    public void func(int i,int[] can, int target,List<Integer> list,List<List<Integer>> ans) {
        if(target == 0){
            ans.add(new ArrayList<>(list));
            return;
        } 
        if(target<0 || i>=can.length) return;
        list.add(can[i]);
        func(i,can,target-can[i],list,ans);
        list.remove(list.size()-1);
        func(i+1,can,target,list,ans);
    }
    public List<List<Integer>> combinationSum(int[] can, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        func(0,can,target,new ArrayList<>(),ans);
        return ans;
    }
}