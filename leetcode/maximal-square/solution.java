class Solution {
    public int func(int r,int c,char[][] matrix,int[][] dp) {
        if(r>=matrix.length || c>=matrix[0].length || matrix[r][c] == '0') return 0;
        if(dp[r][c] != -1) return dp[r][c];
        int val1 = func(r+1,c,matrix,dp);
        int val2 = func(r,c+1,matrix,dp);
        int val3 = func(r+1,c+1,matrix,dp);
        int val = 1 + Math.min(val1,Math.min(val2,val3));
        return dp[r][c] =  val;
    }
    public int maximalSquare(char[][] matrix) {
        int n = matrix.length, m = matrix[0].length;
        int[][] dp = new int[n][m];
        for(int i=0;i<n;i++) Arrays.fill(dp[i],-1);

        int area = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                int val = func(i,j,matrix,dp);
                area = Math.max(area,val);
            }
        }
        return area * area;
    }
}