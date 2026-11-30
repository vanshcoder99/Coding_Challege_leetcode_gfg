class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int profit = 0,mini = Integer.MAX_VALUE;
        for(int r=0;r<n;r++){
            int val = prices[r];
            mini = Math.min(mini,val);
            profit = Math.max(profit,val-mini);
        }
        return profit;
    }
}