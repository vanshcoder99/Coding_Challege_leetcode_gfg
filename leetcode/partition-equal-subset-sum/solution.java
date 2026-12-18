class Solution {
    public boolean func(int i,int[] nums,int target,int[][] dp){
        if(target == 0) return true;
        if(i==0 && nums[0] == target) return true;
        if(target<0 || i < 0) return false;
        if(dp[i][target] != -1) return (dp[i][target] == 1);
        boolean take = false;
        if(target>=nums[i]){
            take = func(i-1,nums,target-nums[i],dp);
        }
        boolean nottake = func(i-1,nums,target,dp);
        dp[i][target] = (take || nottake) ? 1 : 0;
        return take || nottake;
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int tsum = 0;
        for(int i=0;i<n;i++) tsum+=nums[i];
        if(tsum % 2 == 1) return false;
        int target = tsum/2;
        int[][] dp = new int[n][target+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return func(n-1,nums,target,dp);
    }
}