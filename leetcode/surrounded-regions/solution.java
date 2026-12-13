class Solution {
    public void solve(char[][] board) {
        int n = board.length,m = board[0].length;
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if((i == 0 || i == n-1 || j == 0 || j == m-1) && (board[i][j] == 'O')){
                    q.offer(new int[]{i,j});
                    board[i][j] = 'K';
                }
            }
        }
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        while(!q.isEmpty()){
            int[] arr = q.poll();
            int r = arr[0], c = arr[1];
            for(int i=0;i<4;i++){
                int nr = r + delrow[i];
                int nc = c + delcol[i];
                if(nr>=0 && nr<n && nc>=0 && nc<m && board[nr][nc] == 'O'){
                    q.offer(new int[]{nr,nc});
                    board[nr][nc] = 'K';
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j] == 'O'){
                    board[i][j] = 'X';
                }
                else if(board[i][j] == 'K'){
                    board[i][j] = 'O';
                }
            }
        }
    }
}