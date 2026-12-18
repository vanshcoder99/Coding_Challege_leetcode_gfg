class Solution {
    public int func(int amt,int[] coins,int[] dp) {
        if(amt == 0) return 0;
        if(amt < 0) return (int)1e9;
        if(dp[amt] != -1) return dp[amt];
        int mini = Integer.MAX_VALUE;
        for(int i=0;i<coins.length;i++){
            int c = 1 + func(amt-coins[i],coins,dp);
            mini = Math.min(mini,c);
        }
        return dp[amt] = mini;
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[] dp = new int[amount+1];
        Arrays.fill(dp,-1);
        int val = func(amount,coins,dp);
        if(val>(int)1e9) return -1;
        return val;
    }
}