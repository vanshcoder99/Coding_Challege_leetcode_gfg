class Solution {
    public int func(int r, int c,List<List<Integer>> triangle, int[][] dp) {
        if(r == triangle.size() -1) return triangle.get(r).get(c);
        if(dp[r][c] != Integer.MAX_VALUE) return dp[r][c];
        int val1 = triangle.get(r).get(c) + func(r+1,c,triangle,dp);
        int val2 = triangle.get(r).get(c) + func(r+1,c+1,triangle,dp);
        return dp[r][c] = Math.min(val1,val2);
    }

    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int m = triangle.get(n-1).size();
        int[][] dp = new int[n][m];
        for(int i=0;i<n;i++) Arrays.fill(dp[i],Integer.MAX_VALUE);
        return func(0,0,triangle,dp);
    }
}