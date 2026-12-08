class Solution {
    public void dfs(int ro,int co,char[][]board,int[][]vis){
        int[]di={-1,1,0,0};
        int[]dj={0,0,-1,1};
        vis[ro][co]=1;
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<4;i++){
            int nRow=ro+di[i];
            int nCol=co+dj[i];
            if(nRow>=0 && nRow<m && nCol>=0 && nCol<n && board[nRow][nCol]=='O' && vis[nRow][nCol]==0){
                dfs(nRow,nCol,board,vis);
            }
        }
    }
    public void solve(char[][] board) {
      int m=board.length;
      int n=board[0].length;
      int[][]vis=new int[m][n];
      // for first row
      for(int j=0;j<n;j++){
        if(board[0][j]=='O' && vis[0][j]==0){
            dfs(0,j,board,vis);
        }
      } 
      // for last row
      for(int j=0;j<n;j++){
        if(board[m-1][j]=='O' && vis[m-1][j]==0){
            dfs(m-1,j,board,vis);
        }
      }
      // for first column
     for(int i=0;i<m;i++){
        if(board[i][0]=='O' && vis[i][0]==0){
            dfs(i,0,board,vis);
        }
     }
     // for last column
     for(int i=0;i<m;i++){
        if(board[i][n-1]=='O'&& vis[i][n-1]==0){
            dfs(i,n-1,board,vis);
        }
     }
     for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            if(board[i][j]=='O' && vis[i][j]==0){
                board[i][j]='X';
            }
        }
     }
    }
}