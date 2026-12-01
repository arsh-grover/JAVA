class Solution {
    public void solve(char [][]board,List<List<String>>ans,int[]leftRow,int[]upperD,int[]lowerD,int n,int col){
        if(col==n){
            List<String>temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }
        for(int row=0;row<n;row++){
            if(leftRow[row]==0 && upperD[n-1+col-row]==0 && lowerD[row+col]==0){
                board[row][col]='Q';

                leftRow[row]=1;
                upperD[n-1+col-row]=1;
                lowerD[row+col]=1;

                solve(board,ans,leftRow,upperD,lowerD,n,col+1);
                board[row][col]='.';
                leftRow[row]=0;
                upperD[n-1+col-row]=0;
                lowerD[row+col]=0;
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>>ans=new ArrayList<>();
        char [][]board=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        int[]leftRow=new int[n];
        int[]upperD=new int[2*n-1];
        int[]lowerD=new int[2*n-1];

        solve(board,ans,leftRow,upperD,lowerD,n,0);
        return ans;

    }
}