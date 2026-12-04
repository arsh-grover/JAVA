class Solution {
    public int solve(int m,int n,int row,int col,int[][]dp,int ans){
        if(row==m-1 && col==n-1){
            return 1;
        }
        if(dp[row][col]!=-1){
            return dp[row][col];
        }
        int[]dI={1,0};
        int[]dJ={0,1};
        for(int k=0;k<2;k++){
            int delRow=row+dI[k];
            int delCol=col+dJ[k];
            if(delRow>=0 && delRow<m && delCol>=0 && delCol<n){
                ans+=solve(m,n,delRow,delCol,dp,0);
            }
        }
            return dp[row][col]=ans;
    }
    public int uniquePaths(int m, int n) {
        int[][]dp=new int[m][n];
        for(int[]arr:dp){
            Arrays.fill(arr,-1);
        }
        int ans=solve(m,n,0,0,dp,0);
        return ans;

    }
}