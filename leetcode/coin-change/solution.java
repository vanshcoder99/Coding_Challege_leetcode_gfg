class Solution {
    public int func(int amt,int[] coins,int[] dp) {
        if(amt == 0) return 0;
        if(dp[amt] != -1) return dp[amt];
        int mini = Integer.MAX_VALUE;
        for(int i=0;i<coins.length;i++){
            if(amt-coins[i]>=0){
                int c = func(amt-coins[i],coins,dp);
                if(c != Integer.MAX_VALUE){
                    mini = Math.min(mini,c+1);
                }
            }
            
        }
        return dp[amt] = mini;
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[] dp = new int[amount+1];
        Arrays.fill(dp,-1);
        int val = func(amount,coins,dp);
        if(val == Integer.MAX_VALUE) return -1;
        return val;
    }
}