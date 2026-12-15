class Solution {
    public int func(int i,int[] nums,int[] dp) {
        if(i<0) return 0;
        if(i==0) return nums[0];
        if(dp[i] != -1) return dp[i];
        int val1 = nums[i] + func(i-2,nums,dp);
        int val2 = func(i-1,nums,dp);
        return dp[i] = Math.max(val1,val2);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        return func(n-1,nums,dp);
    }
}