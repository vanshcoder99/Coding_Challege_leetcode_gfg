class Solution {
    public int func(int n,int[] dp,int[] cost) {
        if(n==1 || n == 0) return cost[n];
        if(dp[n] != -1) return dp[n];
        int val = 0;
        if(n != cost.length) val = cost[n];
        int left = val + func(n-1,dp,cost);
        int right = val + func(n-2,dp,cost);
        return dp[n] = Math.min(left,right);
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return func(n,dp,cost);
    }
}