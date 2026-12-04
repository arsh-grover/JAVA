class Solution {
    public int solve(int[][]matrix,int m,int n,int row,int col,int[][]dp){
        if(col<0 || col>=n) return Integer.MAX_VALUE;
        if(row==m-1){
            return matrix[row][col];
        }
        if(dp[row][col]!=Integer.MIN_VALUE){
            return dp[row][col];
        }
        
        int leftD=solve(matrix,m,n,row+1,col-1,dp);
        int down=solve(matrix,m,n,row+1,col,dp);
        int rightD=solve(matrix,m,n,row+1,col+1,dp);
        return dp[row][col]=matrix[row][col]+Math.min(leftD,Math.min(down,rightD));
    }
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][]dp=new int[m][n];
        for(int[]arr:dp){
            Arrays.fill(arr,Integer.MIN_VALUE);
        }
        int ans=Integer.MAX_VALUE;
        for(int col=0;col<n;col++){
            ans=Math.min(ans,solve(matrix,m,n,0,col,dp));
        }
        return ans;
    }
}