class Solution {
    public int solve(int row,int col,int[][]mat,int m,int n,int ans,int[][]dp){
        if(row==m-1 && col==n-1){
            return 1;
        }
        if(dp[row][col]!=-1){
            return dp[row][col];
        }
        int[]dI={1,0};
        int[]dJ={0,1};
        for(int k=0;k<2;k++){
            int newRow=row+dI[k];
            int newCol=col+dJ[k];
            if(newRow>=0 && newRow<m && newCol>=0 && newCol<n && mat[newRow][newCol]==0){
                ans+=solve(newRow,newCol,mat,m,n,0,dp);
            }
        }
        return dp[row][col]=ans;
    }
    public int uniquePathsWithObstacles(int[][] mat) {
        if(mat[0][0]==1) return 0;
        int m=mat.length;
        int n=mat[0].length;
        int[][]dp=new int[m][n];

       for(int[]arr:dp){
        Arrays.fill(arr,-1);
       }

       int ans= solve(0,0,mat,m,n,0,dp);
        return ans;
    }   
}