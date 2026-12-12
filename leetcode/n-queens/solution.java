class Solution {
    public boolean canPlace(int r,int c,int n,List<String> board) {
        int row = r, col = c;
        while(row>=0){
            if(board.get(row).charAt(col) == 'Q') return false;
            row--;
        }
        row = r;
        while(row>=0 && col>=0){
            if(board.get(row).charAt(col) == 'Q') return false;
            row--;
            col--;
        }
        row = r;
        col = c;
        while(row>=0 && col<n){
            if(board.get(row).charAt(col) == 'Q') return false;
            row--;
            col++;
        }
        return true;
    }
    public void func(int i,int n,List<String> board,List<List<String>> ans) {
        if(i == n){
            ans.add(new ArrayList<>(board));
            return;
        }
        for(int j=0;j<n;j++){
            if(canPlace(i,j,n,board)){
                char[] str = board.get(i).toCharArray();
                str[j] = 'Q';
                board.set(i,new String(str));
                func(i+1,n,board,ans);
                str[j] = '.';
                board.set(i,new String(str));
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        List<String> board = new ArrayList<>();
        for(int i=0;i<n;i++){
            StringBuilder sb = new StringBuilder();
            for(int j=0;j<n;j++){
                sb.append('.');
            }
            board.add(sb.toString());
        }
        func(0,n,board,ans);
        return ans;
    }
}