class Solution {
    public int dfs(int i,int j,int[][] grid) {
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || grid[i][j] == 0) return 0;
        grid[i][j] = 0;
        int cnt = 1;
        cnt = cnt + dfs(i-1,j,grid) + dfs(i+1,j,grid) + dfs(i,j+1,grid) + dfs(i,j-1,grid);
        return cnt;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        int mcnt = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 1){
                    int cnt = dfs(i,j,grid);
                    mcnt = Math.max(mcnt,cnt);
                }
            }
        }
        return mcnt;
    }
}