class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int cnt1 = 0, cnt2 = 0,min=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                int val = grid[i][j];
                if(val == 2){
                    q.offer(new int[]{i,j,0});
                }
                else if(val == 1) cnt1++;
            }
        }
        if(cnt1 == 0) return 0;
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        while(!q.isEmpty()){
            int[] arr = q.poll();
            int r = arr[0], c = arr[1], mm = arr[2];
            min = Math.max(min,mm);
            for(int i=0;i<4;i++){
                int nr = r + delrow[i];
                int nc = c + delcol[i];
                if(nr>=0 && nc>=0 && nr<n && nc<m && grid[nr][nc] == 1){
                    grid[nr][nc] = 2;
                    q.offer(new int[]{nr,nc,mm+1});
                    cnt2++;
                }
            }
        }

        if(cnt2 != cnt1) return -1;
        return min;
    }
}