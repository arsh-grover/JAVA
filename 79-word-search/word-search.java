class Solution {
    public boolean find(char[][] board, String word,int idx,int i,int j,int m,int n){
        int[]di={-1,1,0,0};
        int[]dj={0,0,-1,1};
        if(idx==word.length()) return true;
        if(i>=m||j>=n||i<0||j<0|| board[i][j]=='#') return false;
        if(board[i][j]!=word.charAt(idx)) return false;
        char temp=board[i][j];
        board[i][j]='#';

        for(int k=0;k<4;k++){
            int delI=i+di[k];
            int delJ=j+dj[k];
            if(find(board,word,idx+1,delI,delJ,m,n)) return true;
        }
        board[i][j]=temp;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]==word.charAt(0) && find(board,word,0,i,j,m,n))
                return true;
            }
        }
        return false;
    }
}