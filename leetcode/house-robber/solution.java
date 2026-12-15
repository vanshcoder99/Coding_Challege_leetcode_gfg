class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int[] dp = new int[n];
        dp[0] = nums[0];
        for(int i=1;i<n;i++){
            int val1 = nums[i];
            if(i>1) val1+=dp[i-2];
            int val2 = dp[i-1];
            dp[i] = Math.max(val1,val2);
        }
        return dp[n-1];
    }
}