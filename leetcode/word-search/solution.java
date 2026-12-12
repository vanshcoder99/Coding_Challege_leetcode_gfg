class Solution {
    public boolean func(int c,int i,int j,boolean[][] vis,char[][] board, String word) {
        if(c == word.length()) return true;
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || vis[i][j] || word.charAt(c) != board[i][j]) return false;
        vis[i][j] = true;
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        for(int k=0;k<4;k++){
           if(func(c+1,i+delrow[k],j+delcol[k],vis,board,word)) return true;
        }
        vis[i][j] = false;

        return false;
    }
    public boolean exist(char[][] board, String word) {
        int n = board.length, m = board[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j] == word.charAt(0)){
                    boolean[][] vis = new boolean[n][m];
                    if(func(0,i,j,vis,board,word)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
}