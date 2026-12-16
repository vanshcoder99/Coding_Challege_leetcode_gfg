class Solution {

    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int m = triangle.get(n-1).size();
        int[][] dp = new int[n][m];
        for(int i=0;i<m;i++){
            dp[n-1][i] = triangle.get(n-1).get(i);
        }
        int i = 0;

        for(int r=n-2;r>=0;r--){
            for(int c=m-2-i;c>=0;c--){
                int val = triangle.get(r).get(c);
                int val1 = val + dp[r+1][c];
                int val2 = val + dp[r+1][c+1];
                dp[r][c] = Math.min(val1,val2);
            }
            i++;
        }
        return dp[0][0];
    }
}