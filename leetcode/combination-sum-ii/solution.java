class Solution {
    public void func(int i,int[] can, int target,List<Integer> list,List<List<Integer>> ans) {
        if(target == 0){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(target<0 || i>=can.length) return;
        list.add(can[i]);
        func(i+1,can,target-can[i],list,ans);
        list.remove(list.size()-1);
        for(int idx=i+1;idx<can.length;idx++){
            if(can[idx]!=can[i]){
               func(idx,can,target,list,ans); 
               break;
            }
        }
    }
    public List<List<Integer>> combinationSum2(int[] can, int target) {
        Arrays.sort(can);
        List<List<Integer>> ans = new ArrayList<>();
        func(0,can,target,new ArrayList<>(),ans);
        return ans;
    }
}