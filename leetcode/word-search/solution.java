class Solution {
    public boolean func(int c,int i,int j,char[][] board, String word) {
        if(c == word.length()) return true;
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || word.charAt(c) != board[i][j]) return false;
        char temp = board[i][j];
        board[i][j] = ' ';
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        for(int k=0;k<4;k++){
           if(func(c+1,i+delrow[k],j+delcol[k],board,word)) return true;
        }
        board[i][j] = temp;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int n = board.length, m = board[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j] == word.charAt(0)){
                    if(func(0,i,j,board,word)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
}